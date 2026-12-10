# Review of docs/ai/l4-testcases.md
Reviewers: kamol-deeyeangyang and Tigger-TH. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| 9: TC-01 / requiresRating / 1950-06-15 / false / RP1, typical before-star… | อยู่ partition ก่อนวันเริ่ม ผล false ตรง @return ของ requiresRating | เก็บ |
| 10: TC-02 / requiresRating / 1968-10-31 / false / BV: one day before start | ค่าขอบของ contract (วันก่อน วันเริ่ม วันหลัง) ผลตรง @return | เก็บ |
| 11: TC-03 / requiresRating / 1968-11-01 / true / BV: exactly on start | ค่าขอบของ contract (วันก่อน วันเริ่ม วันหลัง) ผลตรง @return | เก็บ |
| 12: TC-04 / requiresRating / 1968-11-02 / true / BV: one day after start | ค่าขอบของ contract (วันก่อน วันเริ่ม วันหลัง) ผลตรง @return | เก็บ |
| 13: TC-05 / requiresRating / 1994-09-10 / true / RP2, typical on/after-sta… | ค่ากลางของ partition หลังวันเริ่ม ผลตรง @return | เก็บ |
| 14: TC-06 / requiresRating / 1900-01-01 / false / RP1, far before start | อยู่ partition ก่อนวันเริ่ม ผล false ตรง @return ของ requiresRating | เก็บ |
| 15: TC-07 / requiresRating / LocalDate.MIN / false / RP1, extreme low valu… | ค่าสุดขั้วของ LocalDate ไม่ใช่ค่าขอบของ contract ผลไม่เปลี่ยนที่ค่านี้ | ตัด |
| 16: TC-08 / requiresRating / LocalDate.MAX / true / RP2, extreme high valu… | ค่าสุดขั้วของ LocalDate ไม่ใช่ค่าขอบของ contract ผลไม่เปลี่ยนที่ค่านี้ | ตัด |
| 17: TC-09 / requiresRating / null / NullPointerException / RP3, invalid nu… | ตรง @throws ของ requiresRating เป็นแถวเดียวของ partition null | เก็บ |
| 18: TC-10 / isAllowed / 1950-06-15, null / true / DP1 × RT1, typical | ก่อนวันเริ่ม ไม่มี rating ผล true ตรง @return (ไม่ต้องมี rating) | เก็บ |
| 19: TC-11 / isAllowed / 1950-06-15, G / true / DP1 × RT2 | ก่อนวันเริ่ม มี rating ผล true ตรง @return (มี rating) | เก็บ |
| 20: TC-12 / isAllowed / 1968-10-31, null / true / BV below start × RT1 | ค่าขอบ 1968-10-31 ไม่มี rating ผล true ตรง @return | เก็บ |
| 21: TC-13 / isAllowed / 1968-10-31, NC-17 / true / BV below start × RT2 | ก่อนวันเริ่ม มี rating ผล true ตรง @return (มี rating) | เก็บ |
| 22: TC-14 / isAllowed / 1968-11-01, null / false / BV on start × RT1 | contract ไม่ได้สัญญากรณี false: @return ของ isAllowed เขียนแค่ true if ร่างเดาผล false เอง | แก้ contract ให้ @return สัญญากรณี false ด้วย (โจทย์ 2d) แล้วเก็บ |
| 23: TC-15 / isAllowed / 1968-11-01, G / true / BV on start × RT2 (G) | ค่าขอบวันเริ่ม มี rating ผล true ตรง @return เก็บทุกค่าของ Rating | เก็บ |
| 24: TC-16 / isAllowed / 1968-11-01, PG / true / BV on start × RT2 (PG) | ค่าขอบวันเริ่ม มี rating ผล true ตรง @return เก็บทุกค่าของ Rating | เก็บ |
| 25: TC-17 / isAllowed / 1968-11-01, PG-13 / true / BV on start × RT2 (PG-1… | ค่าขอบวันเริ่ม มี rating ผล true ตรง @return เก็บทุกค่าของ Rating | เก็บ |
| 26: TC-18 / isAllowed / 1968-11-01, R / true / BV on start × RT2 (R) | ค่าขอบวันเริ่ม มี rating ผล true ตรง @return เก็บทุกค่าของ Rating | เก็บ |
| 27: TC-19 / isAllowed / 1968-11-01, NC-17 / true / BV on start × RT2 (NC-1… | ค่าขอบวันเริ่ม มี rating ผล true ตรง @return เก็บทุกค่าของ Rating | เก็บ |
| 28: TC-20 / isAllowed / 1968-11-02, null / false / BV above start × RT1 | contract ไม่ได้สัญญากรณี false: @return ของ isAllowed เขียนแค่ true if ร่างเดาผล false เอง | แก้ contract ให้ @return สัญญากรณี false ด้วย (โจทย์ 2d) แล้วเก็บ |
| 29: TC-21 / isAllowed / 1994-09-10, PG-13 / true / DP2 × RT2, typical | หลังวันเริ่ม มี rating ผล true ตรง @return | เก็บ |
| 30: TC-22 / isAllowed / 2026-11-24, null / false / DP2 × RT1, typical | contract ไม่ได้สัญญากรณี false: @return ของ isAllowed เขียนแค่ true if ร่างเดาผล false เอง | แก้ contract ให้ @return สัญญากรณี false ด้วย (โจทย์ 2d) แล้วเก็บ |
| 31: TC-23 / isAllowed / 1900-01-01, null / true / DP1 × RT1, far before st… | ก่อนวันเริ่ม ไม่มี rating ผล true ตรง @return (ไม่ต้องมี rating) | เก็บ |
| 32: TC-24 / isAllowed / LocalDate.MAX, null / false / DP2 × RT1, extreme h… | ค่าสุดขั้วของ LocalDate ไม่ใช่ค่าขอบของ contract และ TC-22 ครอบคลุมช่องนี้แล้ว | ตัด |
| 33: TC-25 / isAllowed / null, null / NullPointerException / DP3, invalid n… | ตรง @throws ของ isAllowed ครบทั้งสองช่องของแถว null ในตาราง 2a | เก็บ |
| 34: TC-26 / isAllowed / null, G / NullPointerException / DP3 with a rating… | ตรง @throws ของ isAllowed ครบทั้งสองช่องของแถว null ในตาราง 2a | เก็บ |
| 35: TC-27 / MPAA_START (field) / — / LocalDate of 1968-11-01 / Constant va… | ไม่ใช่ test case ของสอง method ไม่ได้เรียก method ใด | ตัด |
| 41: RP1: date before 1968-11-01 → false | partition และผลตรง @return และ @throws ของ requiresRating | เก็บ |
| 42: RP2: date on or after 1968-11-01 → true | partition และผลตรง @return และ @throws ของ requiresRating | เก็บ |
| 43: RP3: null → NullPointerException (invalid) | partition และผลตรง @return และ @throws ของ requiresRating | เก็บ |
| 44: Boundary values: 1968-10-31 (just below), 1968-11-01 (on), 1968-11-02 … | ค่าขอบตรงกับตาราง 2a | เก็บ |
| 45: Extra extremes: LocalDate.MIN and LocalDate.MAX. | ค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ค่าขอบของ contract | ตัด |
| 54: RT2: present. The contract only says that presence matters, so one rep… | เหตุผลสอดคล้องกับการเก็บ TC-15 ถึง TC-19 | เก็บ |
| 55: Expected results by combination: DP1×RT1 → true, DP1×RT2 → true, DP2×R… | DP2×RT1 → false ไม่ได้มาจาก contract ร่างเดาเอง | แก้ contract ให้ @return สัญญากรณี false ด้วย (โจทย์ 2d) แล้วเก็บ |
| 56: Boundary values: date 1968-10-31, 1968-11-01, 1968-11-02, crossed with… | ค่าขอบตรงกับตาราง 2a | เก็บ |
| 61: 1. Whether a specific rating is correct for a given date. For example,… | ระบุถูกว่าไม่ใช่เรื่องที่ class นี้ตัดสิน และไม่เดาผล | เก็บ |
| 62: 2. Whether a 1900 film with no rating should be "allowed" in the wider… | ระบุถูกว่าไม่ใช่เรื่องที่ class นี้ตัดสิน และไม่เดาผล | เก็บ |
| 63: 3. Whether future release dates (after 2026-11-24) are valid input. Th… | contract ให้กฎกับทุกวันที่อยู่แล้ว (on or after) จึงตัดสินแล้ว และอ้าง TC-24 ที่ตัดไปแล้ว | ตัด |
| 64: 4. Whether the class has a private constructor or can be instantiated.… | ไม่ใช่พฤติกรรมที่ black-box test จาก contract ตรวจ | ตัด |
| 65: 5. Whether any exception other than NullPointerException can occur. Th… | ระบุถูกว่า contract สัญญาแค่ NullPointerException จึงทดสอบแค่นั้น | เก็บ |
| 66: 6. Concurrency. The contract says the methods are pure, but it does no… | ไม่ใช่พฤติกรรมที่ black-box test จาก contract ตรวจ | ตัด |
| 67: 7. Whether `MPAA_START` can be changed by reflection. This is outside … | ไม่ใช่พฤติกรรมที่ black-box test จาก contract ตรวจ | ตัด |
| 68: 8. Whether 1968-11-01 is the historically correct start of the MPAA sy… | ระบุถูกว่าไม่ใช่เรื่องที่ class นี้ตัดสิน และไม่เดาผล | เก็บ |
| 71: 1. The Javadoc is the only oracle. Expected values come from its wordi… | สอดคล้องกับ contract หรือมาจากข้อความใน contract เอง | เก็บ |
| 72: 2. `Rating` has exactly the five constants listed, and each is a valid… | สอดคล้องกับ contract หรือมาจากข้อความใน contract เอง | เก็บ |
| 73: 3. Dates use the ISO proleptic Gregorian calendar as `java.time.LocalD… | สอดคล้องกับ contract หรือมาจากข้อความใน contract เอง | เก็บ |
| 74: 4. A null rating means "no rating", as the `@param` text says. | สอดคล้องกับ contract หรือมาจากข้อความใน contract เอง | เก็บ |
| 75: 5. Tests check return values and exceptions only. Both methods have no… | สอดคล้องกับ contract หรือมาจากข้อความใน contract เอง | เก็บ |
| 76: 6. Each call is independent, so no test depends on the order of other … | สอดคล้องกับ contract หรือมาจากข้อความใน contract เอง | เก็บ |
| 77: 7. The 1930 year rule is out of scope for these tests, as the contract… | สอดคล้องกับ contract หรือมาจากข้อความใน contract เอง | เก็บ |
| (ไม่มีในร่าง) ส่วนที่ 3 ไม่ได้ระบุว่า contract ไม่สัญญาผลของ isAllowed เมื่อไม่มี rating ตั้งแต่วันเริ่ม | ร่างเดาผล false ใน TC-14, TC-20, TC-22 และบรรทัด 55 แต่ไม่ได้บอกว่าเดา | เพิ่ม: กรณีที่ contract ไม่ตัดสิน คือผลของ isAllowed เมื่อ rating เป็น null และวันที่ตั้งแต่ 1968-11-01 |

Kept: ค่าขอบ 1968-10-31, 1968-11-01, 1968-11-02 (บรรทัด 10–12 และ 44) เพราะเป็นจุดที่ผลของ requiresRating เปลี่ยนตาม contract และตรงกับตาราง 2a
Counts: แก้ 4 ตัด 9 เพิ่ม 1 เก็บ 37
Contract changed: @return ของ isAllowed (ReleasePolicy.java บรรทัด 40) จะสัญญากรณี false ด้วย แก้ในโจทย์ 2d
