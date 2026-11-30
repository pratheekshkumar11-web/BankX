
"use strict";

/* =========================================
   BANKX - FRONTEND BANKING DEMO
   Browser storage only. Not connected to Java.
========================================= */

const STORAGE_KEY = "bankx_demo_data";

const pageNames = {
    dashboard: "Dashboard",
    accounts: "My Accounts",
    create: "Create Account",
    deposit: "Deposit Money",
    withdraw: "Withdraw Money",
    transfer: "Transfer Money",
    transactions: "Transaction History"
};

let bankData = loadData();
let toastTimer;


/* =========================================
   INITIAL DATA AND STORAGE
========================================= */

function loadData() {
    const savedData = localStorage.getItem(STORAGE_KEY);

    if (savedData) {
        try {
            return JSON.parse(savedData);
        } catch (error) {
            console.error("Could not load BankX data:", error);
        }
    }

    const initialData = {
        nextAccountNumber: 10003,

        accounts: [
            {
                accountNumber: "BX-SB-10001",
                customerName: "BankX User",
                email: "user@bankx.demo",
                phone: "9876543210",
                type: "SAVINGS",
                balance: 52200,
                minimumBalance: 1000,
                overdraftLimit: 0
            },
            {
                accountNumber: "BX-CA-10002",
                customerName: "BankX User",
                email: "user@bankx.demo",
                phone: "9876543210",
                type: "CURRENT",
                balance: 23250,
                minimumBalance: 0,
                overdraftLimit: 5000
            }
        ],

        transactions: [
            {
                id: 1,
                type: "DEPOSIT",
                description: "Salary Credit",
                accountNumber: "BX-SB-10001",
                amount: 24500,
                date: new Date().toISOString(),
                status: "Completed"
            },
            {
                id: 2,
                type: "WITHDRAW",
                description: "Online Shopping",
                accountNumber: "BX-SB-10001",
                amount: 2450,
                date: new Date().toISOString(),
                status: "Completed"
            },
            {
                id: 3,
                type: "TRANSFER_OUT",
                description: "Account Transfer",
                accountNumber: "BX-SB-10001",
                amount: 1000,
                date: new Date().toISOString(),
                status: "Completed"
            }
        ]
    };

    localStorage.setItem(STORAGE_KEY, JSON.stringify(initialData));

    return initialData;
}


function saveData() {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(bankData));
}


/* =========================================
   HELPERS
========================================= */

function formatMoney(amount) {
    return Number(amount).toLocaleString("en-IN", {
        style: "currency",
        currency: "INR",
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
    });
}


function formatDate(dateString) {
    return new Date(dateString).toLocaleDateString("en-IN", {
        day: "2-digit",
        month: "short",
        year: "numeric"
    });
}


function getAccount(accountNumber) {
    return bankData.accounts.find(
        account => account.accountNumber === accountNumber
    );
}


function getAccountTypeName(type) {
    return type === "SAVINGS"
        ? "Savings Account"
        : "Current Account";
}


function getAccountShortName(type) {
    return type === "SAVINGS" ? "Savings" : "Current";
}


function createTransaction(type, description, accountNumber, amount) {
    bankData.transactions.unshift({
        id: Date.now() + Math.random(),
        type: type,
        description: description,
        accountNumber: accountNumber,
        amount: Number(amount),
        date: new Date().toISOString(),
        status: "Completed"
    });
}


function showToast(message) {
    const toast = document.getElementById("toast");

    toast.textContent = message;
    toast.classList.add("show");

    clearTimeout(toastTimer);

    toastTimer = setTimeout(() => {
        toast.classList.remove("show");
    }, 3500);
}


function showEmptyRow(element, message) {
    element.innerHTML = `
        <tr>
            <td colspan="5" class="empty-row">${message}</td>
        </tr>
    `;
}


/* =========================================
   NAVIGATION
========================================= */

const navigationButtons = document.querySelectorAll(".nav-item");
const pages = document.querySelectorAll(".page");


function openPage(pageId) {
    if (!document.getElementById(pageId)) {
        return;
    }

    navigationButtons.forEach(button => {
        button.classList.toggle(
            "active",
            button.dataset.page === pageId
        );
    });

    pages.forEach(page => {
        page.classList.toggle("active", page.id === pageId);
    });

    document.getElementById("pageHeading").textContent =
        pageNames[pageId];

    document.getElementById("breadcrumb").textContent =
        pageNames[pageId];

    refreshAccountSelectors();
}


navigationButtons.forEach(button => {
    button.addEventListener("click", () => {
        openPage(button.dataset.page);
    });
});


document.querySelectorAll("[data-go]").forEach(button => {
    button.addEventListener("click", () => {
        openPage(button.dataset.go);
    });
});


/* =========================================
   ACCOUNT CARDS
========================================= */

function createAccountCard(account) {
    const cardClass = account.type === "CURRENT"
        ? "bank-card current"
        : "bank-card";

    return `
        <article class="${cardClass}">
            <div class="bank-card-top">
                <span>BankX</span>
                <span>▦</span>
            </div>

            <p class="account-label">
                ${getAccountTypeName(account.type)}
            </p>

            <h2>${formatMoney(account.balance)}</h2>

            <div class="account-number">
                <span>${account.accountNumber}</span>
                <span>•••• ${account.accountNumber.slice(-4)}</span>
            </div>

            <p class="account-owner">
                ${escapeHTML(account.customerName)}
            </p>
        </article>
    `;
}


function renderAccountCards() {
    const dashboardAccounts =
        document.getElementById("dashboardAccounts");

    const allAccounts =
        document.getElementById("allAccounts");

    dashboardAccounts.innerHTML = "";
    allAccounts.innerHTML = "";

    if (bankData.accounts.length === 0) {
        dashboardAccounts.innerHTML =
            "<p>No accounts yet. Create your first account.</p>";

        allAccounts.innerHTML =
            "<p>No accounts yet. Create your first account.</p>";

        return;
    }

    bankData.accounts.forEach(account => {
        const card = createAccountCard(account);

        dashboardAccounts.insertAdjacentHTML("beforeend", card);
        allAccounts.insertAdjacentHTML("beforeend", card);
    });
}


/* =========================================
   DASHBOARD SUMMARY
========================================= */

function renderSummary() {
    const totalBalance = bankData.accounts.reduce(
        (total, account) => total + Number(account.balance),
        0
    );

    const totalDeposits = bankData.transactions
        .filter(transaction =>
            transaction.type === "DEPOSIT" ||
            transaction.type === "TRANSFER_IN"
        )
        .reduce((total, transaction) =>
            total + Number(transaction.amount), 0);

    const totalWithdrawals = bankData.transactions
        .filter(transaction =>
            transaction.type === "WITHDRAW" ||
            transaction.type === "TRANSFER_OUT"
        )
        .reduce((total, transaction) =>
            total + Number(transaction.amount), 0);

    document.getElementById("totalBalance").textContent =
        formatMoney(totalBalance);

    document.getElementById("totalDeposits").textContent =
        formatMoney(totalDeposits);

    document.getElementById("totalWithdrawals").textContent =
        formatMoney(totalWithdrawals);
}


/* =========================================
   TRANSACTION TABLE
========================================= */

function getTransactionDirection(transaction) {
    if (transaction.type === "DEPOSIT" ||
        transaction.type === "TRANSFER_IN") {
        return "in";
    }

    return "out";
}


function getTransactionLabel(transaction) {
    switch (transaction.type) {
        case "DEPOSIT":
            return "Deposit";

        case "WITHDRAW":
            return "Withdrawal";

        case "TRANSFER_IN":
            return "Transfer Received";

        case "TRANSFER_OUT":
            return "Transfer Sent";

        default:
            return transaction.type;
    }
}


function createTransactionRow(transaction) {
    const account = getAccount(transaction.accountNumber);

    const direction = getTransactionDirection(transaction);

    const amountClass = direction === "in"
        ? "amount-in"
        : "amount-out";

    const amountSign = direction === "in" ? "+" : "−";

    const accountName = account
        ? getAccountShortName(account.type)
        : "Account";

    return `
        <tr>
            <td>
                <span class="transaction-title">
                    ${escapeHTML(transaction.description)}
                </span>
                <span class="transaction-subtitle">
                    ${getTransactionLabel(transaction)}
                </span>
            </td>

            <td>${accountName}</td>

            <td>${formatDate(transaction.date)}</td>

            <td>
                <span class="${amountClass}">
                    ${amountSign} ${formatMoney(transaction.amount)}
                </span>
            </td>

            <td>
                <span class="status">${transaction.status}</span>
            </td>
        </tr>
    `;
}


function renderTransactions() {
    const recentTransactions =
        document.getElementById("recentTransactions");

    const allTransactions =
        document.getElementById("allTransactions");

    recentTransactions.innerHTML = "";
    allTransactions.innerHTML = "";

    if (bankData.transactions.length === 0) {
        showEmptyRow(recentTransactions, "No transactions yet.");
        showEmptyRow(allTransactions, "No transactions yet.");
        return;
    }

    bankData.transactions.forEach((transaction, index) => {
        const row = createTransactionRow(transaction);

        allTransactions.insertAdjacentHTML("beforeend", row);

        if (index < 5) {
            recentTransactions.insertAdjacentHTML("beforeend", row);
        }
    });
}


/* =========================================
   ACCOUNT SELECTORS
========================================= */

function populateSelect(selectId, includePlaceholder = true) {
    const select = document.getElementById(selectId);

    if (!select) {
        return;
    }

    const previousValue = select.value;

    select.innerHTML = "";

    if (includePlaceholder) {
        const placeholder = document.createElement("option");

        placeholder.value = "";
        placeholder.textContent = "Select an account";

        select.appendChild(placeholder);
    }

    bankData.accounts.forEach(account => {
        const option = document.createElement("option");

        option.value = account.accountNumber;

        option.textContent =
            `${account.accountNumber} - ${account.customerName} (${formatMoney(account.balance)})`;

        select.appendChild(option);
    });

    if (bankData.accounts.some(
        account => account.accountNumber === previousValue
    )) {
        select.value = previousValue;
    }
}


function refreshAccountSelectors() {
    populateSelect("depositAccount");
    populateSelect("withdrawAccount");
    populateSelect("fromAccount");
    populateSelect("toAccount");
}


/* =========================================
   CREATE ACCOUNT
========================================= */

const accountTypeInput =
    document.getElementById("accountType");

const minimumBalanceGroup =
    document.getElementById("minimumBalanceGroup");

const overdraftGroup =
    document.getElementById("overdraftGroup");

const minimumBalanceInput =
    document.getElementById("minimumBalance");

const overdraftInput =
    document.getElementById("overdraftLimit");


accountTypeInput.addEventListener("change", () => {
    const type = accountTypeInput.value;

    minimumBalanceGroup.classList.toggle(
        "hidden",
        type !== "SAVINGS"
    );

    overdraftGroup.classList.toggle(
        "hidden",
        type !== "CURRENT"
    );

    minimumBalanceInput.required = type === "SAVINGS";
    overdraftInput.required = type === "CURRENT";
});


document.getElementById("createAccountForm")
    .addEventListener("submit", event => {

        event.preventDefault();

        const name =
            document.getElementById("customerName").value.trim();

        const email =
            document.getElementById("customerEmail").value.trim();

        const phone =
            document.getElementById("customerPhone").value.trim();

        const type = accountTypeInput.value;

        const initialBalance = Number(
            document.getElementById("initialBalance").value
        );

        const minimumBalance = Number(
            minimumBalanceInput.value
        );

        const overdraftLimit = Number(
            overdraftInput.value
        );

        if (!name || !email || !phone || !type) {
            showToast("Please complete all required fields.");
            return;
        }

        if (!Number.isFinite(initialBalance) ||
            initialBalance < 0) {
            showToast("Enter a valid initial deposit.");
            return;
        }

        if (type === "SAVINGS" &&
            (!Number.isFinite(minimumBalance) ||
                minimumBalance < 0)) {
            showToast("Enter a valid minimum balance.");
            return;
        }

        if (type === "CURRENT" &&
            (!Number.isFinite(overdraftLimit) ||
                overdraftLimit < 0)) {
            showToast("Enter a valid overdraft limit.");
            return;
        }

        const prefix = type === "SAVINGS" ? "SB" : "CA";

        const accountNumber =
            `BX-${prefix}-${bankData.nextAccountNumber}`;

        bankData.nextAccountNumber++;

        const newAccount = {
            accountNumber,
            customerName: name,
            email,
            phone,
            type,
            balance: initialBalance,
            minimumBalance: type === "SAVINGS"
                ? minimumBalance
                : 0,
            overdraftLimit: type === "CURRENT"
                ? overdraftLimit
                : 0
        };

        bankData.accounts.push(newAccount);

        createTransaction(
            "DEPOSIT",
            "Initial Deposit",
            accountNumber,
            initialBalance
        );

        saveData();
        renderAll();

        event.target.reset();

        minimumBalanceGroup.classList.remove("hidden");
        overdraftGroup.classList.add("hidden");

        minimumBalanceInput.required = false;
        overdraftInput.required = false;

        showToast(`Account created: ${accountNumber}`);

        openPage("accounts");
    });


/* =========================================
   DEPOSIT
========================================= */

document.getElementById("depositForm")
    .addEventListener("submit", event => {

        event.preventDefault();

        const accountNumber =
            document.getElementById("depositAccount").value;

        const amount = Number(
            document.getElementById("depositAmount").value
        );

        const account = getAccount(accountNumber);

        if (!account) {
            showToast("Please select a valid account.");
            return;
        }

        if (!Number.isFinite(amount) || amount <= 0) {
            showToast("Deposit amount must be greater than zero.");
            return;
        }

        account.balance += amount;

        createTransaction(
            "DEPOSIT",
            "Cash Deposit",
            accountNumber,
            amount
        );

        saveData();
        renderAll();

        event.target.reset();

        showToast(`Successfully deposited ${formatMoney(amount)}`);
    });


/* =========================================
   WITHDRAW
========================================= */

document.getElementById("withdrawForm")
    .addEventListener("submit", event => {

        event.preventDefault();

        const accountNumber =
            document.getElementById("withdrawAccount").value;

        const amount = Number(
            document.getElementById("withdrawAmount").value
        );

        const account = getAccount(accountNumber);

        if (!account) {
            showToast("Please select a valid account.");
            return;
        }

        if (!Number.isFinite(amount) || amount <= 0) {
            showToast("Withdrawal amount must be greater than zero.");
            return;
        }

        const minimumAllowedBalance =
            account.type === "SAVINGS"
                ? account.minimumBalance
                : -account.overdraftLimit;

        if (account.balance - amount < minimumAllowedBalance) {
            showToast("Insufficient balance for this withdrawal.");
            return;
        }

        account.balance -= amount;

        createTransaction(
            "WITHDRAW",
            "Cash Withdrawal",
            accountNumber,
            amount
        );

        saveData();
        renderAll();

        event.target.reset();

        showToast(`Successfully withdrawn ${formatMoney(amount)}`);
    });


/* =========================================
   TRANSFER
========================================= */

document.getElementById("transferForm")
    .addEventListener("submit", event => {

        event.preventDefault();

        const fromAccountNumber =
            document.getElementById("fromAccount").value;

        const toAccountNumber =
            document.getElementById("toAccount").value;

        const amount = Number(
            document.getElementById("transferAmount").value
        );

        const fromAccount = getAccount(fromAccountNumber);
        const toAccount = getAccount(toAccountNumber);

        if (!fromAccount || !toAccount) {
            showToast("Please select both accounts.");
            return;
        }

        if (fromAccountNumber === toAccountNumber) {
            showToast("Choose two different accounts.");
            return;
        }

        if (!Number.isFinite(amount) || amount <= 0) {
            showToast("Transfer amount must be greater than zero.");
            return;
        }

        const minimumAllowedBalance =
            fromAccount.type === "SAVINGS"
                ? fromAccount.minimumBalance
                : -fromAccount.overdraftLimit;

        if (fromAccount.balance - amount < minimumAllowedBalance) {
            showToast("Insufficient balance for this transfer.");
            return;
        }

        fromAccount.balance -= amount;
        toAccount.balance += amount;

        createTransaction(
            "TRANSFER_OUT",
            `Transfer to ${toAccountNumber}`,
            fromAccountNumber,
            amount
        );

        createTransaction(
            "TRANSFER_IN",
            `Transfer from ${fromAccountNumber}`,
            toAccountNumber,
            amount
        );

        saveData();
        renderAll();

        event.target.reset();

        showToast(`Transfer completed: ${formatMoney(amount)}`);
    });


/* =========================================
   DARK MODE
========================================= */

document.getElementById("themeButton")
    .addEventListener("click", () => {

        document.body.classList.toggle("dark");

        localStorage.setItem(
            "bankx_dark_mode",
            document.body.classList.contains("dark")
        );
    });


if (localStorage.getItem("bankx_dark_mode") === "true") {
    document.body.classList.add("dark");
}


/* =========================================
   SUPPORT BUTTON
========================================= */

document.getElementById("supportButton")
    .addEventListener("click", () => {
        showToast("BankX Support: support@bankx.demo");
    });


/* =========================================
   SAFE HTML TEXT
========================================= */

function escapeHTML(value) {
    return String(value)
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll('"', "&quot;")
        .replaceAll("'", "&#039;");
}


/* =========================================
   RENDER EVERYTHING
========================================= */

function renderAll() {
    renderSummary();
    renderAccountCards();
    renderTransactions();
    refreshAccountSelectors();
}


/* Initial page rendering */
renderAll();
