// This function runs automatically when the page content has finished loading.
document.addEventListener('DOMContentLoaded', function() {
    
    // Find the container for the crypto cards.
    const cryptoContainer = document.getElementById('cryptoContainer');
    
    // If the container exists, call the function to load the crypto prices.
    if (cryptoContainer) {
        loadCryptoPrices();
        // Optional: you can uncomment this line to refresh prices every minute
        // setInterval(loadCryptoPrices, 60000);
    }
});

// This is the function from your reference code that fetches the live data.
async function loadCryptoPrices() {
  const cryptoContainer = document.getElementById("cryptoContainer");
  if (!cryptoContainer) return;

  // Display a loading message while we fetch the data.
  cryptoContainer.innerHTML = "<p>Loading Crypto Market Data...</p>";

  try {
    const res = await fetch(
      "https://api.coingecko.com/api/v3/coins/markets?vs_currency=inr&order=market_cap_desc&per_page=10&page=1&sparkline=false"
    );
    const data = await res.json();

    // Clear the loading message and build the cards.
    cryptoContainer.innerHTML = data
      .map(
        (coin) => `
        <div class="crypto-card">
          <h3>${coin.name} (${coin.symbol.toUpperCase()})</h3>
          <img src="${coin.image}" width="50" alt="${coin.name}">
          <p>💰 ₹${coin.current_price.toLocaleString()}</p>
          <p>📈 24h: 
            <span style="color:${
              coin.price_change_percentage_24h >= 0 ? "#00ff95" : "#ff4d4d"
            };">
              ${coin.price_change_percentage_24h.toFixed(2)}%
            </span>
          </p>
          <button class="trade-btn" onclick="openTradeModal('${
            coin.name
          }')">Trade</button>
        </div>
      `
      )
      .join("");
  } catch (err) {
    console.error("Error fetching crypto data:", err);
    cryptoContainer.innerHTML =
      "<p style='color: #ff4d4d;'>⚠️ Unable to load crypto prices at this time.</p>";
  }
}

// Opens the trade modal when a 'Trade' button is clicked.
// This function is needed for the buttons on the crypto cards.
window.openTradeModal = function (coinName) {
    const modal = document.getElementById("tradeModal");
    if (!modal) return; // Make sure the modal exists

    const selectedCoinEl = document.getElementById("selectedCoin");
    const modalBalanceEl = document.getElementById("modalBalance");
    const mainBalance = document.getElementById("balance").textContent;
    
    selectedCoinEl.textContent = coinName;
    modalBalanceEl.textContent = mainBalance;
    modal.style.display = "flex";
    
    // Set the coin name in the hidden input of the trade form
    document.getElementById("tradeCoinName").value = coinName;
};

// Function to close the modal.
function closeModal() {
    const modal = document.getElementById("tradeModal");
    if(modal) {
        modal.style.display = 'none';
    }
}