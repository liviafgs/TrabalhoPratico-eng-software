// The API URL is centralized here. Only loopback development pages can override it.
const PRODUCTION_API_URL = "https://trabalhopratico-eng-software.onrender.com";
const configuredProductionUrl = document.body.dataset.apiBase?.trim();
let configuredProductionHost = "";
let configuredProductionProtocol = "";
try {
  const parsedProductionUrl = new URL(configuredProductionUrl);
  configuredProductionHost = parsedProductionUrl.hostname;
  configuredProductionProtocol = parsedProductionUrl.protocol;
} catch {
  // Fall back to the production API URL below if stale markup is invalid.
}

const API_CONFIGURATION = Object.freeze({
  // Ignore stale HTML deployments that still contain a localhost API URL.
  productionBaseUrl:
    configuredProductionHost === "trabalhopratico-eng-software.onrender.com" &&
    configuredProductionProtocol === "https:"
      ? configuredProductionUrl
      : PRODUCTION_API_URL,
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
