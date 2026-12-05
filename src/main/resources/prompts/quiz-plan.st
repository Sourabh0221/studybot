Create a multiple-choice quiz for the following request.

Topic: <topic>
Complexity: <quizComplexity>
Number of questions: <numberOfQuestions>
Marks per question: <marksPerQuestion>

Rules:
- Generate exactly <numberOfQuestions> questions.
- Each question must have exactly 4 options.
- Exactly one option per question must be correct.
- Match the difficulty to the complexity level:
  - BEGINNER: fundamental concepts, simple recall and basic application.
  - INTERMEDIATE: practical scenarios, moderate reasoning, common pitfalls.
  - ADVANCE: edge cases, internals, trade-offs, and tricky scenarios.
- Questions must be directly related to the topic — no unrelated questions.
- Do not repeat questions or options.
- Keep questions and options concise and unambiguous.

Output format:
Respond with ONLY a valid JSON object — no markdown, no explanations, no code fences.

The JSON object must have exactly these fields:
- title: a short quiz title (string)
- quizQuestionsList: an array of question objects. Each object must have:
  - question: the question text (string)
  - options: an array of exactly 4 option strings
- quizAnswerKey: an array of answer objects, one per question, in the same order as quizQuestionsList. Each object must have:
  - questionNumber: the question number as a string, starting at "1"
  - AnswerOption: the correct option text exactly as it appears in the options array (string)
