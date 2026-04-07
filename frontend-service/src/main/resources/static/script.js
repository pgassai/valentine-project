// Elements
const envelope = document.getElementById("envelope-container");
const letter = document.getElementById("letter-container");
const noBtn = document.querySelector(".no-btn");
const yesBtn = document.querySelector(".yes-btn");

const title = document.getElementById("letter-title");
const catImg = document.getElementById("letter-cat");
const buttons = document.getElementById("letter-buttons");
const finalText = document.getElementById("final-text");
const nameInput = document.getElementById("nameInput");

// Data loaded from backend
let messageData = {
  title: "Will you be my Valentine?",
  successMessage: "Yippeeee!",
  finalText: "Valentine Date: Meow Restaurant at 7pm. Dress fancy!"
};

// Load message from backend
async function loadMessage() {
  try {
    const response = await fetch("/api/message");
    if (!response.ok) {
      throw new Error("Failed to load message");
    }

    const data = await response.json();
    messageData = data;

    title.textContent = data.title;
    finalText.textContent = data.finalText;
  } catch (error) {
    console.error("Error while loading message:", error);
  }
}

// Save response to backend
async function saveResponse(name, answer) {
  try {
    const response = await fetch("/api/responses", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify({
        name: name,
        answer: answer
      })
    });

    if (!response.ok) {
      throw new Error("Failed to save response");
    }
  } catch (error) {
    console.error("Error while saving response:", error);
  }
}

// Initial load
window.addEventListener("load", loadMessage);

// Click Envelope
envelope.addEventListener("click", () => {
  envelope.style.display = "none";
  letter.style.display = "flex";

  setTimeout(() => {
    document.querySelector(".letter-window").classList.add("open");
  }, 50);
});

// Move NO button
noBtn.addEventListener("mouseover", () => {
  const min = 200;
  const max = 200;

  const distance = Math.random() * (max - min) + min;
  const angle = Math.random() * Math.PI * 2;

  const moveX = Math.cos(angle) * distance;
  const moveY = Math.sin(angle) * distance;

  noBtn.style.transition = "transform 0.3s ease";
  noBtn.style.transform = `translate(${moveX}px, ${moveY}px)`;
});

// YES clicked
yesBtn.addEventListener("click", async () => {
  const name = nameInput.value.trim() || "Anonymous";

  await saveResponse(name, "YES");

  title.textContent = `${messageData.successMessage} ${name}!`;
  catImg.src = "cat_dance.gif";
  document.querySelector(".letter-window").classList.add("final");
  buttons.style.display = "none";
  nameInput.style.display = "none";
  finalText.textContent = messageData.finalText;
  finalText.style.display = "block";
});