const challengeBtn = document.getElementById("challengeBtn");
const wordInput = document.getElementById("wordInput");

const champion = document.getElementById("champion");
const question = document.getElementById("question");
const reason = document.getElementById("reason");

const streak = document.getElementById("streak");
const best = document.getElementById("best");

const championCard = document.querySelector(".champion-card");

let currentStreak = 0;
let bestScore = Number(localStorage.getItem("bestScore")) || 0;

best.innerText = bestScore;

// =========================
// Main Game Function
// =========================
async function playGame() {

    const challenger = wordInput.value.trim();

    if (challenger === "") {
        alert("Please enter something!");
        return;
    }

    try {

        // Loading State
        challengeBtn.disabled = true;
        challengeBtn.innerText = "🤖 Judging...";

        const response = await fetch("/judge", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({

                current: champion.innerText,
                challenger: challenger

            })

        });

        const data = await response.json();

        console.log(data);

        // Show AI Reason
        reason.innerText = data.reason;

        if (data.winner === "challenger") {

            // Champion Update
            champion.innerText = challenger.toUpperCase();

            // Animation
            championCard.classList.add("animate");

            setTimeout(() => {
                championCard.classList.remove("animate");
            }, 500);

            // Question Update
            question.innerText =
                    "WHAT BEATS " + challenger.toUpperCase() + "?";

            // Streak
            currentStreak++;
            streak.innerText = currentStreak;

            // Best Score
            if (currentStreak > bestScore) {

                bestScore = currentStreak;
                best.innerText = bestScore;

                localStorage.setItem("bestScore", bestScore);

            }

        } else {

            currentStreak = 0;
            streak.innerText = 0;

        }

        wordInput.value = "";
        wordInput.focus();

    } catch (error) {

        console.error(error);

        reason.innerText = "❌ Something went wrong!";

    } finally {

        challengeBtn.disabled = false;
        challengeBtn.innerText = "Challenge!";

    }

}

// =========================
// Button Click
// =========================
challengeBtn.addEventListener("click", playGame);

// =========================
// Enter Key Support
// =========================
wordInput.addEventListener("keydown", function (event) {

    if (event.key === "Enter") {
        playGame();
    }

});