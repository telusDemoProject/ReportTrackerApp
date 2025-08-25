@echo off
echo Fixing JUnit 4 to JUnit 5 imports...

powershell -Command "(Get-Content 'src/test/java/com/mb/app/r/dsp/test/serviceImpl/JiraDataServiceTest.java') -replace 'import org.junit.Test;', 'import org.junit.jupiter.api.Test;' -replace '@Test\s+public void', '@Test void' | Set-Content 'src/test/java/com/mb/app/r/dsp/test/serviceImpl/JiraDataServiceTest.java'"

powershell -Command "(Get-Content 'src/test/java/com/mb/app/r/dsp/test/serviceImpl/JiraAuthenticateServiceTest.java') -replace 'import org.junit.Test;', 'import org.junit.jupiter.api.Test;' -replace '@Test\s+public void', '@Test void' | Set-Content 'src/test/java/com/mb/app/r/dsp/test/serviceImpl/JiraAuthenticateServiceTest.java'"

powershell -Command "(Get-Content 'src/test/java/com/mb/app/r/dsp/test/serviceImpl/HttpServiceTest.java') -replace 'import static org.junit.Assert.*;', 'import static org.junit.jupiter.api.Assertions.*;' -replace 'import org.junit.Test;', 'import org.junit.jupiter.api.Test;' -replace '@Test\s+public void', '@Test void' | Set-Content 'src/test/java/com/mb/app/r/dsp/test/serviceImpl/HttpServiceTest.java'"

powershell -Command "(Get-Content 'src/test/java/com/mb/app/r/dsp/test/util/FileUtilTest.java') -replace 'import static org.junit.Assert.*;', 'import static org.junit.jupiter.api.Assertions.*;' -replace 'import org.junit.Test;', 'import org.junit.jupiter.api.Test;' -replace '@Test\s+public void', '@Test void' | Set-Content 'src/test/java/com/mb/app/r/dsp/test/util/FileUtilTest.java'"

powershell -Command "(Get-Content 'src/test/java/com/mb/app/r/dsp/test/util/CsvUtilTest.java') -replace 'import static org.junit.Assert.*;', 'import static org.junit.jupiter.api.Assertions.*;' -replace 'import org.junit.Test;', 'import org.junit.jupiter.api.Test;' -replace '@Test\s+public void', '@Test void' | Set-Content 'src/test/java/com/mb/app/r/dsp/test/util/CsvUtilTest.java'"

powershell -Command "(Get-Content 'src/test/java/com/mb/app/r/dsp/test/validationImpl/ValidatorTest.java') -replace 'import static org.junit.Assert.*;', 'import static org.junit.jupiter.api.Assertions.*;' -replace 'import org.junit.Test;', 'import org.junit.jupiter.api.Test;' -replace '@Test\s+public void', '@Test void' | Set-Content 'src/test/java/com/mb/app/r/dsp/test/validationImpl/ValidatorTest.java'"

powershell -Command "(Get-Content 'src/test/java/com/mb/app/r/dsp/test/util/DateUtilTest.java') -replace 'import static org.junit.Assert.*;', 'import static org.junit.jupiter.api.Assertions.*;' -replace 'import org.junit.Test;', 'import org.junit.jupiter.api.Test;' -replace '@Test\s+public void', '@Test void' | Set-Content 'src/test/java/com/mb/app/r/dsp/test/util/DateUtilTest.java'"

powershell -Command "(Get-Content 'src/test/java/com/mb/app/r/dsp/test/daoImpl/JiraReportDAOTest.java') -replace 'import org.junit.Test;', 'import org.junit.jupiter.api.Test;' -replace '@Test\s+public void', '@Test void' | Set-Content 'src/test/java/com/mb/app/r/dsp/test/daoImpl/JiraReportDAOTest.java'"

powershell -Command "(Get-Content 'src/test/java/com/mb/app/r/dsp/test/serviceImpl/JiraScheduleServiceTest.java') -replace 'import static org.junit.Assert.*;', 'import static org.junit.jupiter.api.Assertions.*;' -replace 'import org.junit.Test;', 'import org.junit.jupiter.api.Test;' -replace '@Test\s+public void', '@Test void' | Set-Content 'src/test/java/com/mb/app/r/dsp/test/serviceImpl/JiraScheduleServiceTest.java'"

powershell -Command "(Get-Content 'src/test/java/com/mb/app/r/dsp/test/JiraDeeperConsoleTest.java') -replace 'import org.junit.Test;', 'import org.junit.jupiter.api.Test;' -replace '@Test\s+public void', '@Test void' | Set-Content 'src/test/java/com/mb/app/r/dsp/test/JiraDeeperConsoleTest.java'"

powershell -Command "(Get-Content 'src/test/java/com/mb/app/r/dsp/test/JiraDeeperReportTest.java') -replace 'import org.junit.Test;', 'import org.junit.jupiter.api.Test;' -replace '@Test\s+public void', '@Test void' | Set-Content 'src/test/java/com/mb/app/r/dsp/test/JiraDeeperReportTest.java'"

echo Done fixing JUnit imports!