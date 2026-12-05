// Verifie que l'utilisateur est connecte, sinon retour au login
function verifierConnexion() {
  if (!sessionStorage.getItem("auth")) {
    window.location.href = "/index.html";
  }
}

// Deconnexion : on efface les identifiants et on retourne au login
function deconnecter() {
  sessionStorage.clear();
  window.location.href = "/index.html";
}

// Fonction generique pour appeler l'API avec l'authentification
async function apiGet(url) {
  const auth = sessionStorage.getItem("auth");
  const response = await fetch(url, {
    headers: { "Authorization": "Basic " + auth }
  });
  if (!response.ok) throw new Error("Erreur API : " + response.status);
  return response.json();
}

async function apiPost(url, data) {
  const auth = sessionStorage.getItem("auth");
  const response = await fetch(url, {
    method: "POST",
    headers: {
      "Authorization": "Basic " + auth,
      "Content-Type": "application/json"
    },
    body: JSON.stringify(data)
  });
  if (!response.ok) {
    const texte = await response.text();
    throw new Error(texte || "Erreur lors de l'enregistrement");
  }
  return response.json();
}

async function apiPut(url) {
  const auth = sessionStorage.getItem("auth");
  const response = await fetch(url, {
    method: "PUT",
    headers: { "Authorization": "Basic " + auth }
  });
  if (!response.ok) throw new Error("Erreur API : " + response.status);
  return response.json();
}

async function apiDelete(url) {
  const auth = sessionStorage.getItem("auth");
  const response = await fetch(url, {
    method: "DELETE",
    headers: { "Authorization": "Basic " + auth }
  });
  if (!response.ok) throw new Error("Erreur API : " + response.status);
}