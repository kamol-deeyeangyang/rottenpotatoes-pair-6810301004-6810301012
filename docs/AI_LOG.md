# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-08 | @Tigger-TH | Claude Opus 5.5 (Claude Code) | แบบร่าง storyboard แบบตัวอักษร `docs/ai/l3-storyboard-check-out.md`, `docs/ai/l3-storyboard-check-in.md` | เทียบกับ story #2, #3 บน board และ intent ของทีม ใช้รหัสผู้ยืมสมมติ | Kept เป็นแบบร่าง ภาพจริงวาดมือ |
| 2026-12-22 | @kamol-deeyeangyang and @Tigger-TH | Claude Code (Claude Sonnet 5.5) | MoviesController handlers index, newForm and create | 3 slice tests green on the draft; running app: GET /movies/1 was {"detail":"No static resource movies/1.","instance":"/movies/1","status":404,"title":"Not Found"} and the rating list showed only choose; our 2 tests for these were red on the draft and green after our fix | kept index, newForm and create; added show and ratings |
