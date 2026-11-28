// The API URL is centralized here. Only loopback development pages can override it.
const API_CONFIGURATION = Object.freeze({
  productionBaseUrl: "https://trabalhopratico-eng-software.onrender.com",
  developmentBaseUrl: "http://localhost:8080",
});

const isLocalDevelopment = ["localhost", "127.0.0.1"].includes(
  window.location.hostname,
);
const developmentOverride = isLocalDevelopment
  ? new URLSearchParams(window.location.search).get("apiBase")
  : null;

window.CONEXAO_API_BASE_URL = (
  developmentOverride ||
  (isLocalDevelopment
    ? API_CONFIGURATION.developmentBaseUrl
    : API_CONFIGURATION.productionBaseUrl)
).replace(/\/+$/, "");
