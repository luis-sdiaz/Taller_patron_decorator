function buildHero() {
    const name = document.getElementById("name").value || "Héroe";
    const sword = document.getElementById("sword").checked;
    const armor = document.getElementById("armor").checked;
    const power = document.getElementById("power").checked;
    const buff = document.getElementById("buff").checked;

    const url = `/build?name=${encodeURIComponent(name)}&sword=${sword}&armor=${armor}&power=${power}&buff=${buff}`;

    fetch(url)
        .then(response => response.json())
        .then(data => {
            document.getElementById("heroDisplayName").textContent = data.heroName.toUpperCase();
            document.getElementById("enemyDisplayName").textContent = data.enemyName.toUpperCase();

            updateHeroLook(data.heroDescription);

            const heroHealthPercent = Math.min((data.heroHealth / 150) * 100, 100);
            document.getElementById("heroHealthBar").style.width = heroHealthPercent + "%";

            if (data.winner === data.heroName) {
                document.getElementById("enemyHealthBar").style.width = "22%";
                document.getElementById("heroHealthBar").style.width = heroHealthPercent + "%";
            } else {
                document.getElementById("enemyHealthBar").style.width = "100%";
                document.getElementById("heroHealthBar").style.width = "24%";
            }

            const winnerText = data.winner === data.heroName
                ? "🏆 Victoria para " + data.heroName
                : "☠ Derrota... gana " + data.enemyName;

            document.getElementById("winnerBanner").textContent = winnerText;

            const text =
                "Nombre: " + data.heroName + "\n" +
                "Descripción: " + data.heroDescription + "\n" +
                "Vida: " + data.heroHealth + "\n" +
                "Ataque: " + data.heroAttack + "\n" +
                "Defensa: " + data.heroDefense + "\n" +
                "Magia: " + data.heroMagic + "\n" +
                "Velocidad: " + data.heroSpeed + "\n" +
                "Enemigo: " + data.enemyName + "\n" +
                "Ganador: " + data.winner;

            document.getElementById("result").textContent = text;

            animateBattle(data.winner === data.heroName);
        })
        .catch(error => {
            document.getElementById("result").textContent = "Error al simular combate";
            document.getElementById("winnerBanner").textContent = "No se pudo ejecutar el combate";
            console.error(error);
        });
}

function animateBattle(heroWins) {
    const heroSprite = document.getElementById("heroSprite");
    const enemySprite = document.getElementById("enemySprite");
    const heroSlash = document.getElementById("heroSlash");
    const enemySlash = document.getElementById("enemySlash");

    clearBattleClasses(heroSprite, enemySprite, heroSlash, enemySlash);

    setTimeout(() => {
        heroSprite.classList.add("hero-attack");
        heroSlash.classList.add("show-slash");
        enemySprite.classList.add("enemy-hit");
    }, 80);

    setTimeout(() => {
        clearBattleClasses(heroSprite, enemySprite, heroSlash, enemySlash);

        enemySprite.classList.add("enemy-attack");
        enemySlash.classList.add("show-slash");
        heroSprite.classList.add("hero-hit");
    }, 520);

    setTimeout(() => {
        clearBattleClasses(heroSprite, enemySprite, heroSlash, enemySlash);

        if (heroWins) {
            heroSprite.classList.add("hero-attack");
            heroSlash.classList.add("show-slash");
            enemySprite.classList.add("enemy-hit");
        } else {
            enemySprite.classList.add("enemy-attack");
            enemySlash.classList.add("show-slash");
            heroSprite.classList.add("hero-hit");
        }
    }, 980);

    setTimeout(() => {
        clearBattleClasses(heroSprite, enemySprite, heroSlash, enemySlash);
    }, 1350);
}

function clearBattleClasses(heroSprite, enemySprite, heroSlash, enemySlash) {
    heroSprite.classList.remove("hero-attack", "hero-hit");
    enemySprite.classList.remove("enemy-attack", "enemy-hit");
    heroSlash.classList.remove("show-slash");
    enemySlash.classList.remove("show-slash");
}

function updateHeroLook(description) {
    const crest = document.querySelector(".hero-crest");
    const cape = document.querySelector(".hero-cape");
    const sword = document.querySelector(".hero-sword");
    const swordTip = document.querySelector(".hero-sword-tip");
    const body = document.querySelector(".hero-body");
    const shield = document.querySelector(".hero-shield");

    crest.style.fill = "#2fd0ff";
    cape.style.fill = "#29d8ff";
    sword.style.fill = "#d9e8ff";
    swordTip.style.fill = "#ffffff";
    body.style.fill = "#4f7dff";
    shield.style.fill = "#26395f";

    if (description.includes("Fire Power")) {
        crest.style.fill = "#ff9b2f";
        cape.style.fill = "#ff5a36";
        sword.style.fill = "#ffd28a";
        swordTip.style.fill = "#fff2d1";
    }

    if (description.includes("Steel Armor")) {
        body.style.fill = "#7387b4";
        shield.style.fill = "#1f2c47";
    }

    if (description.includes("Rage Buff")) {
        cape.style.fill = "#ff2f6e";
    }
}