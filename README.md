# 1.4.1_EscapeRoom
# PLTW CSA 1.4.1 — Escape Room Project Backlog

**Team Members:** Jiya & Sneha  
**Development Model:** Pair Programming (Driver & Navigator)

**Link to video:** https://docs.google.com/videos/d/1YNM2D4SpcW_JHNrASOmGgtdj66kc3dzjgfvBnlcjaUU/play 

## Project Backlog
# Escape Room Project (PLTW CSA 1.4.1)

**Team Members:** Jiya & Sneha  
**Workflow:** Pair Programming (Driver writes code & commits from their own GitHub account; Navigator reviews logic, checks edge cases, and references `GameGUI` Javadoc).  
**Status Key:** `To Do` → `In Progress` → `Done`

## Project Backlog
### Milestone 1: Setup, Extraction & Investigation
| Task | Jiya / Sneha | Date Completed |
| :--- | :--- | :--- |
| **Extract Starter Code:** Extract `CSA_141_EscapeRoom_Starter.zip` into the `EscapeRoom` folder, verify it compiles/runs, and push initial files to GitHub | Sneha | 12/08/2026 |
| **Create Shared GitHub Repo & README Backlog:** Set up shared repository with both collaborators and add this backlog to `README.md` | Jiya | 12/08/26 |
| **Analyze Starter Code & `GameGUI` Javadoc:** review `GameGUI` methods (`endGame`, `getSteps`, `isTrap`, `movePlayer`, `pickupPrize`, `replay`, `springTrap`) | Sneha | 12/08/26 |

### Milestone 2: Planning & Design
| Task | Jiya / Sneha | Date Completed |
| :--- | :--- | :--- |
| **Pseudocode / Flowchart:** Map out the `while (play)` loop, `Scanner` input, grid bounds (`m = 60`), and movement/jump logic | Jiya | 12/09/26 |
| **Map Requirements** Map all starter-code and Java requirements to milestones | Sneha | 12/09/26 |

### Milestone 3: Core Loop, Help & Invalid Input
| Task | Jiya / Sneha | Date Completed |
| :--- | :--- | :--- |
| **Command Loop, `help` (`?`) & Invalid Input Penalty:** Build `while (play)` loop; print valid commands on `help`/`?` with no score change; deduct points on unrecognized input in `else` | Jiya | 12/14/26 |

### Milestone 4: Movement, Jumping & Board Interactions
| Task | Jiya / Sneha | Date Completed |
| :--- | :--- | :--- |
| **Basic Movement (`r`, `l`, `u`, `d`) & Off-Grid/Wall Penalty:** Move 1 space (`m = 60`), increment score on valid moves, and decrease score if going off-grid or hitting a wall | Jiya | 12/14/26 |
| **Jump Movement (`jr`, `jl`, `ju`, `jd`):** Jump over 1 space, enforce cannot jump over walls, and update score from `GameGUI` return value | Sneha | 12/15/26 |
| **Trap Handling (`isTrap` & `springTrap`):** Check `isTrap` first; spring trap to increase score, or apply score penalty if no trap exists | Sneha | 12/15/26 |
| **Prize Pickup (`pickup` / `p`):** Call `pickupPrize()` to increase score, or apply score penalty if no prize is present | Sneha | 12/15/26 |

### Milestone 5: Replay, End-Game & Optional Polish
| Task | Jiya / Sneha | Date Completed |
| :--- | :--- | :--- |
| **Replay Command (`replay`):** Display current score and step count (`getSteps()`) before calling `replay()` to reset the same board | Jiya | — |
| **Quit (`q`) & Far-Right-Wall End Condition:** Increase score and end game at far right wall; apply penalty if quitting early; update `score += game.endGame()` | Jiya | — |
| *(Optional)* **Custom Player Sprite (`player.png`):** Create and add custom `player.png` on disk | Sneha | — |

### Milestone 6: Code Quality, Testing & Documentation
| Task | Jiya / Sneha | Date Completed |
| :--- | :--- | :--- |
| **Java Standards Audit & Regression Testing:** Verify `.equals()`, `if/else if/else`, compound Boolean, `++`, static & non-static `GameGUI` calls, zero runtime errors, and full testing | Jiya | — |
| **Code Comments & Output Screenshots:** Add comments explaining purpose, flowchart logic, and requirements; capture GUI and console screenshots | Sneha | — |
| **PLTW Evaluation & Conclusion Questions:** Record actual vs. estimated milestone times, note challenges/fixes, complete gallery walk, and answer Conclusion Questions 1–2 | Jiya | — |

### Milestone 7: Showcase & Canvas Submission
| Task | Jiya / Sneha | Date Completed |
| :--- | :--- | :--- |
| **Live Presentation OR Walkthrough Video:** Demo game, walk through backlog, and explain their own Java code segments (with both voices if video) | Sneha & Jiya | — |
| **Canvas Submission Checklist:** Submit Git repo URL (with individual commits), backlog link/screenshot, commented `EscapeRoom.java` + screenshots, and presentation/video | Sneha & Jiya | — |
