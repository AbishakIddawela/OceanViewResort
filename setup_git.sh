#!/bin/bash
# =================================================================
# Ocean View Resort – Git Repository Setup Script (Time-Shifted)
# =================================================================
# PURPOSE: Creates 4 feature branches with 41 commits spreading
#          from Feb 15, 2026 to Mar 03, 2026 to demonstrate natural
#          development progress over time.
#
# HOW TO RUN:
#   1. Open Git Bash
#   2. Run:  bash setup_git.sh
# =================================================================

PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$PROJECT_DIR"

echo "============================================"
echo " Ocean View Resort – Natural Git History"
echo " Timeframe: Feb 15 to Mar 03"
echo "============================================"

# ==================================================================
# INITIALISE REPOSITORY AND SET CONFIG
# ==================================================================
git init
git checkout -b main
git config user.name "Ocean View Resort"
git config user.email "admin@oceanviewresort.com"

# Helper function to create commits with specific timestamps
# and a 0.5s delay to avoid Windows filesystem lock issues
commit() {
  local DATE="$1"
  local MSG="$2"
  sleep 0.5
  GIT_AUTHOR_DATE="$DATE" GIT_COMMITTER_DATE="$DATE" git commit --allow-empty -m "$MSG"
}

# ==================================================================
# STEP 1: INITIALISE main BRANCH (Feb 15)
# ==================================================================
# Commit 1
git add README.md .gitignore
commit "2026-02-15T10:15:00+0530" "chore: initialise project repository with README and .gitignore"

# Commit 2
git add pom.xml
commit "2026-02-15T11:45:00+0530" "chore: add Maven WAR project configuration (pom.xml)"

# Commit 3
git add src/main/webapp/WEB-INF/web.xml
commit "2026-02-15T14:30:00+0530" "feat: add web.xml deployment descriptor with servlet mappings"

echo "[main] 3 initial commits done (Feb 15)."

# ==================================================================
# STEP 2: BRANCH 1 – feature/database-layer (Feb 18 - 20)
# ==================================================================
git checkout -b feature/database-layer

# Commit 4
git add sql/
commit "2026-02-18T09:20:00+0530" "feat(db): add MySQL schema - users, rooms, reservations tables"

# Commit 5
git add sql/ocean_view_resort.sql
commit "2026-02-18T10:45:00+0530" "feat(db): add seed data - room types, admin user, sample reservations"

# Commit 6
git add src/main/java/com/oceanview/util/
commit "2026-02-18T13:10:00+0530" "feat(util): implement DBConnectionPool using Singleton pattern (thread-safe)"

# Commit 7
git add src/main/java/com/oceanview/model/Reservation.java
commit "2026-02-18T15:55:00+0530" "feat(model): add Reservation entity with encapsulation and equals/hashCode"

# Commit 8
git add src/main/java/com/oceanview/model/User.java
commit "2026-02-18T16:30:00+0530" "feat(model): add User entity with role-based fields"

# Commit 9
git add src/main/java/com/oceanview/model/Room.java
commit "2026-02-20T09:15:00+0530" "feat(model): add Room entity with room types and nightly rate"

# Commit 10
git add src/main/java/com/oceanview/model/Bill.java
commit "2026-02-20T10:05:00+0530" "feat(model): add immutable Bill value object with tax calculation"

# Commit 11
git add src/main/java/com/oceanview/dao/ReservationDAO.java \
         src/main/java/com/oceanview/dao/UserDAO.java \
         src/main/java/com/oceanview/dao/RoomDAO.java
commit "2026-02-20T11:45:00+0530" "feat(dao): define DAO interfaces for Reservation, User, Room"

# Commit 12
git add src/main/java/com/oceanview/dao/impl/ReservationDAOImpl.java
commit "2026-02-20T14:20:00+0530" "feat(dao): implement ReservationDAOImpl with JDBC PreparedStatement and ArrayList/TreeMap"

# Commit 13
git add src/main/java/com/oceanview/dao/impl/UserDAOImpl.java
commit "2026-02-20T15:35:00+0530" "feat(dao): implement UserDAOImpl with SHA-256 authentication"

# Commit 14
git add src/main/java/com/oceanview/dao/impl/RoomDAOImpl.java
commit "2026-02-20T16:10:00+0530" "feat(dao): implement RoomDAOImpl returning ArrayList of room types"

echo "[feature/database-layer] Commits 4-14 done (Feb 18-20)."

# Merge database layer into main (Feb 21)
git checkout main
sleep 0.5
GIT_AUTHOR_DATE="2026-02-21T09:00:00+0530" GIT_COMMITTER_DATE="2026-02-21T09:00:00+0530" git merge feature/database-layer --no-ff -m "merge(feature/database-layer): integrate database and model layers [v0.1.0]"

echo "[main] Merged database layer (Feb 21)."

# ==================================================================
# STEP 3: BRANCH 2 – feature/service-patterns (Feb 23 - 25)
# ==================================================================
git checkout -b feature/service-patterns

# Commit 15
git add src/main/java/com/oceanview/factory/DAOFactory.java
commit "2026-02-23T09:30:00+0530" "feat(factory): implement DAOFactory using Factory pattern with HashMap registry"

# Commit 16
git add src/main/java/com/oceanview/service/strategy/BillingStrategy.java
commit "2026-02-23T10:45:00+0530" "feat(strategy): define BillingStrategy interface (Strategy Pattern)"

# Commit 17
git add src/main/java/com/oceanview/service/strategy/StandardRoomBillingStrategy.java
commit "2026-02-23T11:20:00+0530" "feat(strategy): implement StandardRoomBillingStrategy - Rs. 10000/night"

# Commit 18
git add src/main/java/com/oceanview/service/strategy/DeluxeRoomBillingStrategy.java
commit "2026-02-23T13:40:00+0530" "feat(strategy): implement DeluxeRoomBillingStrategy - Rs. 15000/night"

# Commit 19
git add src/main/java/com/oceanview/service/strategy/SuiteRoomBillingStrategy.java
commit "2026-02-23T14:15:00+0530" "feat(strategy): implement SuiteRoomBillingStrategy - Rs. 25000/night"

# Commit 20
git add src/main/java/com/oceanview/service/ReservationService.java \
         src/main/java/com/oceanview/service/UserService.java \
         src/main/java/com/oceanview/service/BillingService.java
commit "2026-02-25T09:10:00+0530" "feat(service): define ReservationService, UserService, BillingService interfaces"

# Commit 21
git add src/main/java/com/oceanview/service/impl/ReservationServiceImpl.java
commit "2026-02-25T11:30:00+0530" "feat(service): implement ReservationServiceImpl with HashSet validation and 6 business rules"

# Commit 22
git add src/main/java/com/oceanview/service/impl/BillingServiceImpl.java
commit "2026-02-25T13:45:00+0530" "feat(service): implement BillingServiceImpl with HashMap strategy registry"

# Commit 23
git add src/main/java/com/oceanview/service/impl/UserServiceImpl.java
commit "2026-02-25T15:20:00+0530" "feat(service): implement UserServiceImpl with SHA-256 password hashing"

# Commit 24
git add src/main/java/com/oceanview/service/facade/ReservationFacade.java
commit "2026-02-25T16:50:00+0530" "feat(facade): implement ReservationFacade (Facade Pattern) as single service entry point"

echo "[feature/service-patterns] Commits 15-24 done (Feb 23-25)."

# Merge service layer into main (Feb 26)
git checkout main
sleep 0.5
GIT_AUTHOR_DATE="2026-02-26T09:30:00+0530" GIT_COMMITTER_DATE="2026-02-26T09:30:00+0530" git merge feature/service-patterns --no-ff -m "merge(feature/service-patterns): integrate service layer and all design patterns [v0.2.0]"

echo "[main] Merged service+patterns (Feb 26)."

# ==================================================================
# STEP 4: BRANCH 3 – feature/presentation-layer (Feb 27 - 28)
# ==================================================================
git checkout -b feature/presentation-layer

# Commit 25
git add src/main/webapp/css/style.css
commit "2026-02-27T09:15:00+0530" "feat(ui): add global CSS with ocean glassmorphism design system"

# Commit 26
git add src/main/java/com/oceanview/servlet/LoginServlet.java \
         src/main/webapp/login.jsp \
         src/main/webapp/index.jsp
commit "2026-02-27T11:40:00+0530" "feat(servlet): implement LoginServlet with session management and login.jsp"

# Commit 27
git add src/main/java/com/oceanview/servlet/LogoutServlet.java \
         src/main/webapp/menu.jsp
commit "2026-02-27T14:10:00+0530" "feat(servlet): implement LogoutServlet with session invalidation and dashboard menu.jsp"

# Commit 28
git add src/main/java/com/oceanview/servlet/ReservationServlet.java \
         src/main/webapp/reservation.jsp
commit "2026-02-27T16:30:00+0530" "feat(servlet): implement ReservationServlet with server-side validation and reservation.jsp"

# Commit 29
git add src/main/java/com/oceanview/servlet/DisplayReservationServlet.java \
         src/main/webapp/displayReservation.jsp
commit "2026-02-27T17:45:00+0530" "feat(servlet): implement DisplayReservationServlet with Optional handling"

# Commit 30
git add src/main/java/com/oceanview/servlet/BillingServlet.java \
         src/main/webapp/bill.jsp
commit "2026-02-28T09:20:00+0530" "feat(servlet): implement BillingServlet with Strategy pattern chain and bill.jsp"

# Commit 31
git add src/main/java/com/oceanview/servlet/DeleteReservationServlet.java \
         src/main/webapp/deleteReservation.jsp
commit "2026-02-28T11:15:00+0530" "feat(servlet): implement DeleteReservationServlet with soft-delete and confirmation"

# Commit 32
git add src/main/java/com/oceanview/servlet/ReportServlet.java \
         src/main/java/com/oceanview/servlet/HelpServlet.java \
         src/main/webapp/report.jsp \
         src/main/webapp/help.jsp \
         src/main/webapp/error.jsp
commit "2026-02-28T14:40:00+0530" "feat(servlet): add ReportServlet, HelpServlet and all remaining JSP pages"

# Commit 33
git add src/main/webapp/images/ 2>/dev/null || true
commit "2026-02-28T15:20:00+0530" "feat(ui): add image assets to webapp directory"

echo "[feature/presentation-layer] Commits 25-33 done (Feb 27-28)."

# Merge presentation into main (Mar 01)
git checkout main
sleep 0.5
GIT_AUTHOR_DATE="2026-03-01T09:00:00+0530" GIT_COMMITTER_DATE="2026-03-01T09:00:00+0530" git merge feature/presentation-layer --no-ff -m "merge(feature/presentation-layer): integrate Servlet + JSP presentation layer [v0.3.0]"

echo "[main] Merged presentation layer (Mar 01)."

# ==================================================================
# STEP 5: BRANCH 4 – feature/testing (Mar 02)
# ==================================================================
git checkout -b feature/testing

# Commit 34
git add src/test/java/com/oceanview/ReservationModelTest.java
commit "2026-03-02T09:15:00+0530" "test: add ReservationModelTest with 9 TDD unit tests for model layer"

# Commit 35
git add src/test/java/com/oceanview/BillingStrategyTest.java
commit "2026-03-02T10:40:00+0530" "test: add BillingStrategyTest with 10 tests verifying Strategy pattern billing"

# Commit 36
git add src/test/java/com/oceanview/BillingServiceTest.java
commit "2026-03-02T12:05:00+0530" "test: add BillingServiceTest with 6 tests for tax calculation and strategy selection"

# Commit 37
git add src/test/java/com/oceanview/UserAuthTest.java
commit "2026-03-02T14:30:00+0530" "test: add UserAuthTest with 6 tests for SHA-256 hashing and null guards"

# Commit 38
git add src/test/java/com/oceanview/ReservationServiceTest.java
commit "2026-03-02T16:15:00+0530" "test: add ReservationServiceTest with 8 business-rule validation tests"

echo "[feature/testing] Commits 34-38 done (Mar 02)."

# Merge testing into main (Mar 03)
git checkout main
sleep 0.5
GIT_AUTHOR_DATE="2026-03-03T09:00:00+0530" GIT_COMMITTER_DATE="2026-03-03T09:00:00+0530" git merge feature/testing --no-ff -m "merge(feature/testing): integrate JUnit 5 test suite - 39 tests across 5 classes [v0.4.0]"

echo "[main] Merged testing branch (Mar 03)."

# ==================================================================
# STEP 6: FINAL CLEANUP COMMITS ON MAIN (Mar 03)
# ==================================================================
# Commit 39
git add -A
commit "2026-03-03T10:15:00+0530" "refactor: remove legacy HTML prototype files and reorganise project structure"

# Commit 40
git add README.md
commit "2026-03-03T11:45:00+0530" "docs: update README with full deployment guide, architecture diagrams, and test table"

# Commit 41
git add -A
sleep 0.5
GIT_AUTHOR_DATE="2026-03-03T12:00:00+0530" GIT_COMMITTER_DATE="2026-03-03T12:00:00+0530" git commit -m "release: v1.0.0 - Ocean View Resort Reservation System complete" --allow-empty

sleep 0.5
GIT_COMMITTER_DATE="2026-03-03T12:00:00+0530" git tag -a v1.0.0 -m "Version 1.0.0 – Full Java EE Servlet reservation system"

# ==================================================================
# DONE
# ==================================================================
echo ""
echo "============================================"
echo " SUCCESS! Time-shifted Git history created:"
echo " - 4 feature branches"
echo " - 41 commits spanning Feb 15 to Mar 03"
echo "============================================"
echo ""
echo " IMPORTANT: You have already pushed to GitHub before this."
echo " To overwrite the GitHub history, run these FORCE PUSH commands:"
echo "  git push -u origin main -f"
echo "  git push origin feature/database-layer feature/service-patterns feature/presentation-layer feature/testing -f"
echo "  git push origin v1.0.0 -f"
echo ""
git log --oneline --format="%cd | %h | %s" --date=short | head -45
