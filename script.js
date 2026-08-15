// ===============================
// ONLINE EXAMINATION SYSTEM
// ===============================

// Demo user
let user = {
    username: "student",
    password: "student123",
    displayName: "Student"
};


// ===============================
// QUESTIONS
// ===============================

const questions = [

    {
        question: "Which keyword is used to create a class in Java?",
        options: ["class", "struct", "define", "object"],
        answer: 0
    },

    {
        question: "Which language is used to style HTML pages?",
        options: ["Java", "CSS", "Python", "SQL"],
        answer: 1
    },

    {
        question: "Which symbol is used for comments in Java?",
        options: ["//", "<!-- -->", "#", "**"],
        answer: 0
    },

    {
        question: "Which method is the entry point of a Java program?",
        options: [
            "start()",
            "run()",
            "main()",
            "execute()"
        ],
        answer: 2
    },

    {
        question: "Which HTML tag is used to create a paragraph?",
        options: ["<p>", "<h1>", "<div>", "<br>"],
        answer: 0
    },

    {
        question: "Which keyword is used to inherit a class in Java?",
        options: [
            "implements",
            "extends",
            "inherits",
            "super"
        ],
        answer: 1
    },

    {
        question: "Which of these is a JavaScript data type?",
        options: [
            "String",
            "Integer",
            "Character",
            "All of these"
        ],
        answer: 3
    },

    {
        question: "Which component is used for multiple-choice selection in Swing?",
        options: [
            "JButton",
            "JLabel",
            "JRadioButton",
            "JTextField"
        ],
        answer: 2
    },

    {
        question: "Which keyword creates an object in Java?",
        options: [
            "create",
            "object",
            "new",
            "class"
        ],
        answer: 2
    },

    {
        question: "Which technology is used to make web pages interactive?",
        options: [
            "JavaScript",
            "CSS",
            "HTML",
            "SQL"
        ],
        answer: 0
    }

];


// ===============================
// VARIABLES
// ===============================

let currentQuestion = 0;

let selectedAnswers =
    new Array(questions.length).fill(-1);

let timeLeft = 30 * 60;

let timerInterval = null;

let examStartTime = null;


// ===============================
// LOGIN
// ===============================

const loginForm =
    document.getElementById("loginForm");

if (loginForm) {

    loginForm.addEventListener("submit", function(event) {

        event.preventDefault();

        const username =
            document.getElementById("username").value;

        const password =
            document.getElementById("password").value;

        const message =
            document.getElementById("loginMessage");


        if (
            username === user.username &&
            password === user.password
        ) {

            sessionStorage.setItem(
                "loggedIn",
                "true"
            );

            sessionStorage.setItem(
                "username",
                username
            );

            window.location.href =
                "profile.html";

        } else {

            message.textContent =
                "Invalid username or password.";

            message.style.color = "red";
        }

    });

}


// ===============================
// PROFILE
// ===============================

const profileForm =
    document.getElementById("profileForm");

if (profileForm) {

    const loggedIn =
        sessionStorage.getItem("loggedIn");

    if (loggedIn !== "true") {
        window.location.href = "index.html";
    }


    profileForm.addEventListener(
        "submit",
        function(event) {

            event.preventDefault();

            const displayName =
                document.getElementById(
                    "displayName"
                ).value;

            const newPassword =
                document.getElementById(
                    "newPassword"
                ).value;

            const confirmPassword =
                document.getElementById(
                    "confirmPassword"
                ).value;

            const message =
                document.getElementById(
                    "profileMessage"
                );


            if (newPassword !== confirmPassword) {

                message.textContent =
                    "Passwords do not match.";

                message.style.color = "red";

                return;
            }


            user.displayName =
                displayName;

            user.password =
                newPassword;


            sessionStorage.setItem(
                "displayName",
                displayName
            );


            window.location.href =
                "exam.html";

        }
    );

}


// ===============================
// EXAM
// ===============================

if (
    window.location.pathname.endsWith(
        "exam.html"
    )
) {

    const loggedIn =
        sessionStorage.getItem("loggedIn");

    if (loggedIn !== "true") {

        window.location.href =
            "index.html";

    } else {

        startExam();

    }

}


function startExam() {

    const displayName =
        sessionStorage.getItem(
            "displayName"
        ) || "Student";


    document.getElementById(
        "studentName"
    ).textContent =
        "Student: " + displayName;


    document.getElementById(
        "totalQuestions"
    ).textContent =
        questions.length;


    examStartTime =
        Date.now();


    showQuestion();

    updateTimer();

    timerInterval =
        setInterval(
            updateTimer,
            1000
        );

}


// ===============================
// DISPLAY QUESTION
// ===============================

function showQuestion() {

    const question =
        questions[currentQuestion];


    document.getElementById(
        "questionNumber"
    ).textContent =
        currentQuestion + 1;


    document.getElementById(
        "questionText"
    ).textContent =
        question.question;


    const optionsDiv =
        document.getElementById(
            "options"
        );


    optionsDiv.innerHTML = "";


    question.options.forEach(
        function(option, index) {

            const label =
                document.createElement(
                    "label"
                );

            label.className =
                "option";


            const radio =
                document.createElement(
                    "input"
                );

            radio.type =
                "radio";

            radio.name =
                "answer";

            radio.value =
                index;


            if (
                selectedAnswers[
                    currentQuestion
                ] === index
            ) {

                radio.checked = true;

            }


            radio.addEventListener(
                "change",
                function() {

                    selectedAnswers[
                        currentQuestion
                    ] = index;

                }
            );


            label.appendChild(radio);

            label.appendChild(
                document.createTextNode(
                    option
                )
            );


            optionsDiv.appendChild(
                label
            );

        }
    );


    document.getElementById(
        "previousBtn"
    ).disabled =
        currentQuestion === 0;


    document.getElementById(
        "nextBtn"
    ).disabled =
        currentQuestion ===
        questions.length - 1;

}


// ===============================
// NEXT QUESTION
// ===============================

function nextQuestion() {

    if (
        currentQuestion <
        questions.length - 1
    ) {

        currentQuestion++;

        showQuestion();

    }

}


// ===============================
// PREVIOUS QUESTION
// ===============================

function previousQuestion() {

    if (currentQuestion > 0) {

        currentQuestion--;

        showQuestion();

    }

}


// ===============================
// TIMER
// ===============================

function updateTimer() {

    const minutes =
        Math.floor(
            timeLeft / 60
        );

    const seconds =
        timeLeft % 60;


    document.getElementById(
        "timer"
    ).textContent =
        String(minutes).padStart(
            2,
            "0"
        )
        +
        ":"
        +
        String(seconds).padStart(
            2,
            "0"
        );


    if (timeLeft <= 0) {

        clearInterval(
            timerInterval
        );

        alert(
            "Time is over. Your exam will be submitted automatically."
        );

        submitExam();

        return;

    }


    timeLeft--;

}


// ===============================
// MANUAL SUBMIT
// ===============================

function manualSubmit() {

    const confirmSubmit =
        confirm(
            "Are you sure you want to submit the exam?"
        );


    if (confirmSubmit) {

        submitExam();

    }

}


// ===============================
// SUBMIT EXAM
// ===============================

function submitExam() {

    clearInterval(
        timerInterval
    );


    let score = 0;

    let correct = 0;

    let incorrect = 0;

    let unanswered = 0;


    questions.forEach(
        function(question, index) {

            const selected =
                selectedAnswers[index];


            if (selected === -1) {

                unanswered++;

            }

            else if (
                selected ===
                question.answer
            ) {

                score++;

                correct++;

            }

            else {

                incorrect++;

            }

        }
    );


    const timeTaken =
        Math.floor(
            (Date.now() -
                examStartTime) / 1000
        );


    const result = {

        score: score,

        total: questions.length,

        correct: correct,

        incorrect: incorrect,

        unanswered: unanswered,

        timeTaken: timeTaken,

        answers: selectedAnswers

    };


    sessionStorage.setItem(
        "examResult",
        JSON.stringify(result)
    );


    window.location.href =
        "result.html";

}


// ===============================
// RESULT PAGE
// ===============================

if (
    window.location.pathname.endsWith(
        "result.html"
    )
) {

    displayResult();

}


function displayResult() {

    const resultData =
        sessionStorage.getItem(
            "examResult"
        );


    if (!resultData) {

        window.location.href =
            "index.html";

        return;

    }


    const result =
        JSON.parse(resultData);


    const displayName =
        sessionStorage.getItem(
            "displayName"
        ) || "Student";


    document.getElementById(
        "resultStudent"
    ).textContent =
        displayName;


    document.getElementById(
        "score"
    ).textContent =
        "Score: "
        +
        result.score
        +
        " / "
        +
        result.total;


    const percentage =
        (
            result.score /
            result.total *
            100
        ).toFixed(1);


    document.getElementById(
        "percentage"
    ).textContent =
        percentage + "%";


    document.getElementById(
        "correctCount"
    ).textContent =
        result.correct;


    document.getElementById(
        "incorrectCount"
    ).textContent =
        result.incorrect;


    document.getElementById(
        "unansweredCount"
    ).textContent =
        result.unanswered;


    document.getElementById(
        "timeTaken"
    ).textContent =
        formatTime(
            result.timeTaken
        );


    const breakdown =
        document.getElementById(
            "breakdown"
        );


    breakdown.innerHTML = "";


    questions.forEach(
        function(question, index) {

            const item =
                document.createElement(
                    "div"
                );


            const selected =
                result.answers[index];


            let status;

            let className;


            if (selected === -1) {

                status =
                    "Unanswered";

                className =
                    "unanswered";

            }

            else if (
                selected ===
                question.answer
            ) {

                status =
                    "Correct";

                className =
                    "correct";

            }

            else {

                status =
                    "Incorrect";

                className =
                    "incorrect";

            }


            item.className =
                "breakdown-item "
                +
                className;


            item.innerHTML =

                "<strong>Question "
                +
                (index + 1)
                +
                ":</strong> "
                +
                status
                +
                "<br>"
                +
                "Correct Answer: "
                +
                question.options[
                    question.answer
                ];


            if (selected !== -1) {

                item.innerHTML +=
                    "<br>Your Answer: "
                    +
                    question.options[
                        selected
                    ];

            }


            breakdown.appendChild(
                item
            );

        }
    );

}


// ===============================
// FORMAT TIME
// ===============================

function formatTime(seconds) {

    const minutes =
        Math.floor(
            seconds / 60
        );

    const remainingSeconds =
        seconds % 60;


    return (
        String(minutes).padStart(
            2,
            "0"
        )
        +
        ":"
        +
        String(
            remainingSeconds
        ).padStart(
            2,
            "0"
        )
    );

}


// ===============================
// LOGOUT
// ===============================

function logout() {

    sessionStorage.clear();

    window.location.href =
        "index.html";

}


// ===============================
// CLOSE / BACK WARNING
// ===============================

if (
    window.location.pathname.endsWith(
        "exam.html"
    )
) {

    window.addEventListener(
        "beforeunload",
        function(event) {

            event.preventDefault();

            event.returnValue = "";

        }
    );

}