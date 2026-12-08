# 1.4.1_EscapeRoom
# PLTW CSA 1.4.1 — Escape Room Project Backlog

**Team Members:** Jiya & Sneha  
**Development Model:** Pair Programming (Driver & Navigator)

## Project Backlog
# Escape Room Project (PLTW CSA 1.4.1)

**Team Members:** Jiya & Sneha  
**Workflow:** Pair Programming (Driver writes code & commits from their own GitHub account; Navigator reviews logic, checks edge cases, and references `GameGUI` Javadoc).  
**Status Key:** `To Do` → `In Progress` → `Done`

## Project Backlog

### Milestone 1: Setup, Extraction & Investigation
| ID | Task | Owner (Driver / Nav) | Status | Acceptance Criteria |
| :--- | :--- | :--- | :--- | :--- |
| **1.1** | **Extract Starter Code** | **Sneha** (Driver) / Jiya (Nav) | **Done** | Extracted `CSA_141_EscapeRoom_Starter.zip` into the `EscapeRoom` folder, verified it compiles/runs, and pushed initial files to GitHub. |
| **1.2** | **Create Shared GitHub Repo & README Backlog** | **Jiya** (Driver) / Sneha (Nav) | In Progress | Shared repository created with both Jiya and Sneha as collaborators; backlog added to `README.md` with `To Do → In Progress → Done` tracking. |
| **1.3** | **Analyze Starter Code & `GameGUI` Javadoc** | **Both** | To Do | Answer PLTW guiding questions (classes, `main` entry point, class purposes, solution location) and review `GameGUI` Javadoc (`endGame`, `getSteps`, `isTrap`, `movePlayer`, `pickupPrize`, `replay`, `springTrap`). |

### Milestone 2: Planning & Design
| ID | Task | Owner (Driver / Nav) | Status | Acceptance Criteria |
| :--- | :--- | :--- | :--- | :--- |
| **2.1** | **Pseudocode / Flowchart for Game Loop & Bounds** | **Jiya** (Driver) / Sneha (Nav) | To Do | Pseudocode or flowchart covering the `while (play)` loop, `Scanner` input, grid bounds (`m = 60`), and movement/jump logic. |
| **2.2** | **Map Requirements & Get Teacher Approval** | **Sneha** (Driver) / Jiya (Nav) | To Do | Map all starter-code and class requirements (`.equals()`, `if/else if/else`, compound Boolean, `++`) to milestones; get teacher sign-off. |

### Milestone 3: Core Loop, Help & Invalid Input
| ID | Task | Owner (Driver / Nav) | Status | Acceptance Criteria |
| :--- | :--- | :--- | :--- | :--- |
| **3.1** | **Command Loop, `help` (`?`) & Invalid Input Penalty** | **Jiya** (Driver) / Sneha (Nav) | To Do | `while (play)` reads user input; `help`/`?` prints all valid commands with **no score change**; unrecognized commands hit `else` and **deduct points**. Committed by Jiya. |

### Milestone 4: Movement, Jumping & Board Interactions
| ID | Task | Owner (Driver / Nav) | Status | Acceptance Criteria |
| :--- | :--- | :--- | :--- | :--- |
| **4.1** | **Basic Movement (`r`, `l`, `u`, `d`) & Off-Grid/Wall Penalty** | **Jiya** (Driver) / Sneha (Nav) | To Do | Moves 1 space (`m = 60`), increments score on valid moves, and **decreases score** if attempting to go off-grid or hit a wall. Committed by Jiya. |
| **4.2** | **Jump Movement (`jr`, `jl`, `ju`, `jd`)** | **Sneha** (Driver) / Jiya (Nav) | To Do | Jumps over 1 space, enforces **cannot jump over walls**, and updates score from `GameGUI` return value. Committed by Sneha. |
| **4.3** | **Trap Handling (`isTrap` & `springTrap`)** | **Jiya** (Driver) / Sneha (Nav) | To Do | Checks `isTrap` first; springs trap to **increase score**, or applies **score penalty** if no trap exists. Committed by Jiya. |
| **4.4** | **Prize Pickup (`pickup` / `p`)** | **Sneha** (Driver) / Jiya (Nav) | To Do | Calls `pickupPrize()` to **increase score**; applies **score penalty** if no prize is present. Committed by Sneha. |

### Milestone 5: Replay, End-Game & Optional Polish
| ID | Task | Owner (Driver / Nav) | Status | Acceptance Criteria |
| :--- | :--- | :--- | :--- | :--- |
| **5.1** | **Replay Command (`replay`)** | **Sneha** (Driver) / Jiya (Nav) | To Do | Displays current score and step count (`getSteps()`) before calling `replay()` to reset the same board for replay. Committed by Sneha. |
| **5.2** | **Quit (`q`) & Far-Right-Wall End Condition** | **Jiya** (Driver) / Sneha (Nav) | To Do | Reaching far right wall **increases score** and ends game; quitting without reaching far right wall applies **penalty**; updates `score += game.endGame()`. Committed by Jiya. |
| **5.3** | *(Optional)* **Custom Player Sprite (`player.png`)** | **Sneha** (Driver) / Jiya (Nav) | To Do | Add custom `player.png` on disk if time permits. |

### Milestone 6: Code Quality, Testing & Documentation
| ID | Task | Owner | Status | Acceptance Criteria |
| :--- | :--- | :--- | :--- | :--- |
| **6.1** | **Java Standards Audit & Regression Testing** | **Jiya** | To Do | Verify `.equals()` for Strings, `if / else if / else`, at least one **compound Boolean expression**, `++`, static & non-static `GameGUI` calls, zero runtime errors, and full regression testing. |
| **6.2** | **Code Comments & Output Screenshots** | **Sneha** | To Do | Add comments explaining program purpose, flowchart logic, and requirements; capture clear GUI and console output screenshots with explanations. |
| **6.3** | **PLTW Evaluation & Conclusion Questions** | **Both** | To Do | Record actual vs. estimated milestone times, note challenges/fixes, complete gallery walk, and answer Conclusion Questions 1–2. |

### Milestone 7: Showcase & Canvas Submission
| ID | Task | Owner | Status | Acceptance Criteria |
| :--- | :--- | :--- | :--- | :--- |
| **7.1** | **Live Presentation OR Walkthrough Video** | **Both** | To Do | **Option A (Live):** Demo game, walk through backlog/times, Jiya explains 1 Java code segment & Sneha explains 1 Java code segment (including variables).<br>**Option B (Video):** Real-time screen recording with **both Jiya's and Sneha's voices** explaining their respective code. |
| **7.2** | **Canvas Submission Checklist** | **Both** | To Do | Submit: (1) Git Repo URL with individual commits from Jiya & Sneha, (2) Backlog link/screenshot, (3) Commented `EscapeRoom.java` + game & console screenshots, (4) Presentation or Walkthrough Video. |
