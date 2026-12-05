Create a structured study plan for the following request.

Topic: <topic>
Student Level: <level>
Duration: <days> days

Rules:
- Divide the topic into exactly <days> days.
- Each day must cover one focused concept or skill — do not combine unrelated topics.
- Order days logically, from fundamentals to advanced.
- For each day, provide 2-4 concrete topics and 2-4 actionable tasks.
- Tasks should be specific and completable (e.g., "Write a program that...", "Solve 5 practice problems on...").
- Adapt difficulty to the student's level: beginner gets fundamentals and analogies, advanced gets depth, edge cases, and production-level concerns.
- Keep titles and descriptions concise.

Output format:
Respond with ONLY a valid JSON object — no markdown, no explanations, no code fences.

The JSON object must have exactly these fields:
- title: a short plan title (string)
- description: a 1-2 sentence overview of what the student will learn (string)
- studyDays: an array with one object per day. Each object must have:
  - day: the day number as an integer, starting at 1
  - title: the day's topic title (string)
  - topics: an array of 2-4 topic strings
  - tasks: an array of 2-4 actionable task strings
