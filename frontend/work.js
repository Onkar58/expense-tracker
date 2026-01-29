const API_BASE = "http://localhost:8080/api";

// -------------------- VIEW SWITCHING --------------------
function switchView(viewName) {
  document.getElementById("view-dashboard").classList.add("hidden-view");
  document.getElementById("view-transactions").classList.add("hidden-view");

  document.getElementById("view-" + viewName).classList.remove("hidden-view");

  document
    .querySelectorAll(".nav-link")
    .forEach((el) => el.classList.remove("active"));
  document.getElementById("nav-" + viewName).classList.add("active");
}

// -------------------- MODAL --------------------
function openModal() {
  document.getElementById("expense-modal").style.display = "flex";
}

function closeModal() {
  document.getElementById("expense-modal").style.display = "none";
  document.getElementById("input-amt").value = "";
}
function openIncomeModal() {
  document.getElementById("income-modal").style.display = "flex";
}

function closeIncomeModal() {
  document.getElementById("income-modal").style.display = "none";
  document.getElementById("income-amt").value = "";
  document.getElementById("income-cat").value = "";
}

function saveIncome() {
  const amount = parseFloat(document.getElementById("income-amt").value);
  const categoryName = document.getElementById("income-cat").value;

  if (!amount || !categoryName) {
    return alert("Enter valid income details");
  }

  fetch(`${API_BASE}/incomes`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ amount, categoryName }),
  })
    .then((res) => res.json())
    .then(() => {
      closeIncomeModal();
      loadDashboard();
    })
    .catch(() => alert("Failed to add income"));
}

// -------------------- DASHBOARD --------------------
function loadDashboard() {
  fetch(`${API_BASE}/dashboard`)
    .then((res) => res.json())
    .then((d) => {
      document.getElementById("val-balance").innerText = `₹${d.balance}`;
      document.getElementById("val-daily").innerText = `₹${d.todayExpense}`;
      document.getElementById("val-health").innerText = d.healthStatus;
    })
    .catch(() => alert("Failed to load dashboard"));
}

// -------------------- CATEGORIES --------------------
function loadCategories() {
  fetch(`${API_BASE}/categories`)
    .then((res) => res.json())
    .then((categories) => {
      const select = document.getElementById("input-cat");
      select.innerHTML = "";

      categories.forEach((c) => {
        const opt = document.createElement("option");
        opt.value = c.name; // IMPORTANT: categoryName
        opt.textContent = c.name;
        select.appendChild(opt);
      });
    })
    .catch(() => alert("Failed to load categories"));
}

// -------------------- ADD EXPENSE --------------------
function saveExpense() {
  const amount = parseFloat(document.getElementById("input-amt").value);
  const categoryName = document.getElementById("input-cat").value;

  if (!amount || amount <= 0) {
    return alert("Enter a valid amount");
  }

  const payload = {
    amount,
    categoryName,
  };

  fetch(`${API_BASE}/expenses`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(payload),
  })
    .then((res) => {
      if (!res.ok) throw new Error();
      return res.json();
    })
    .then(() => {
      closeModal();
      loadDashboard();
      loadExpenses();
    })
    .catch(() => alert("Failed to add expense"));
}

// -------------------- TRANSACTIONS --------------------
function loadExpenses() {
  fetch(`${API_BASE}/expenses`)
    .then((res) => res.json())
    .then((expenses) => {
      const log = document.getElementById("transaction-log");

      if (!expenses.length) {
        log.innerHTML = "No transactions yet.";
        return;
      }

      log.innerHTML = expenses
        .map((e) => {
          const time = new Date(e.createdAt).toLocaleString();
          return `
          <div class="flex justify-between items-center border-b py-2">
            <div>
              <span class="px-2 py-1 text-xs rounded bg-gray-100 mr-2">
                ${e.categoryName}
              </span>
              <div class="text-xs text-gray-400">${time}</div>
            </div>
            <span class="font-semibold text-red-500">₹${e.amount}</span>
          </div>
        `;
        })
        .join("");
    });
}
let chart;

function loadMonthlyChart() {
  fetch(`${API_BASE}/expenses`)
    .then((res) => res.json())
    .then((expenses) => {
      const monthly = {};

      expenses.forEach((e) => {
        const date = new Date(e.createdAt);
        const key = `${date.getMonth() + 1}/${date.getFullYear()}`;
        monthly[key] = (monthly[key] || 0) + e.amount;
      });

      const labels = Object.keys(monthly);
      const data = Object.values(monthly);

      if (chart) chart.destroy();

      chart = new Chart(document.getElementById("monthlyChart"), {
        type: "bar",
        data: {
          labels,
          datasets: [
            {
              label: "Expenses",
              data,
            },
          ],
        },
      });
    });
}

// -------------------- INIT --------------------
document.addEventListener("DOMContentLoaded", () => {
  loadDashboard();
  loadCategories();
  loadExpenses();
  loadMonthlyChart();
});
