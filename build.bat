@echo off
echo ==============================================
echo  Compiling Auspify Java Internship Tasks...
echo ==============================================

if not exist bin mkdir bin

javac -d bin Task1_StudentManagementSystem\src\task1\*.java Task2_NumberGuessingGame\src\task2\*.java Task4_BankManagementSystem\src\task4\*.java Task6_OnlineQuizApplication\src\task6\*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo [SUCCESS] All tasks compiled successfully into bin\ directory!
    echo.
    echo To run a task, use:
    echo   java -cp bin task1.StudentManagementSystem
    echo   java -cp bin task2.NumberGuessingGame
    echo   java -cp bin task4.BankManagementSystem
    echo   java -cp bin task6.OnlineQuizApplication
) else (
    echo.
    echo [ERROR] Compilation failed. Please check error logs above.
)
echo ==============================================
pause
