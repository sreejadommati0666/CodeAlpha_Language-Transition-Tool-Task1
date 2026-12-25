async function translateText() {

    const input = document.getElementById("inputText").value;
    const source = document.getElementById("sourceLanguage").value;
    const target = document.getElementById("targetLanguage").value;

    const output = document.getElementById("outputText");
    const message = document.getElementById("message");
    const button = document.getElementById("translateButton");

    if (input.trim() === "") {
        message.innerText = "Please enter some text!";
        return;
    }

    if (source === target) {
        output.innerText = input;
        message.innerText = "Both languages are the same.";
        return;
    }

    button.disabled = true;
    button.innerText = "Translating...";
    output.innerText = "";
    message.innerText = "";

    try {
        const url =
            "https://api.mymemory.translated.net/get?" +
            new URLSearchParams({
                q: input,
                langpair: source + "|" + target
            });

        const response = await fetch(url);
        const data = await response.json();

        if (!response.ok || data.responseStatus !== 200) {
            throw new Error(
                data.responseDetails || "Translation failed."
            );
        }

        output.innerText = data.responseData.translatedText;
        message.innerText = "Translation completed!";

    } catch (error) {
        output.innerText = "Unable to translate.";
        message.innerText = error.message;
    } finally {
        button.disabled = false;
        button.innerText = "Translate";
    }
}

function copyText() {

    const text = document.getElementById("outputText").innerText;
    const message = document.getElementById("message");

    if (!text || text === "Your translation will appear here." ||
        text === "Unable to translate.") {
        message.innerText = "Nothing to copy!";
        return;
    }

    navigator.clipboard.writeText(text)
        .then(() => {
            message.innerText = "Text copied successfully!";
        })
        .catch(() => {
            message.innerText = "Unable to copy text.";
        });
}
