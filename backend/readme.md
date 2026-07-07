# cd "c:\Users\PC\OneDrive\Desktop\Git\Prop-Ai\backend"
# & "C:\Program Files\Apache\apache-maven-3.9.16\bin\mvn.cmd" spring-boot:run



# Kill the PORT
Get-NetTCPConnection -LocalPort 8081 -State Listen | Select-Object -First 1 | Format-List; if ($?) { $p = Get-Process -Id (Get-NetTCPConnection -LocalPort 8081 -State Listen).OwningProcess -ErrorAction SilentlyContinue; if ($p) { $p | Select-Object Id, ProcessName, Path } }

# stop the port 
Stop-Process -Id 14300 -Force; Start-Sleep -Seconds 1; Get-NetTCPConnection -LocalPort 8081 -State Listen | Select-Object -First 1 | Format-List

Get-Process -Id 14300 -ErrorAction SilentlyContinue | Format-List Id,ProcessName,Path,StartTime; netstat -ano | Select-String ":8081"

if (Get-Process -Id 14300 -ErrorAction SilentlyContinue) { 'PROC-ALIVE' } else { 'PROC-DEAD' }; if (Get-NetTCPConnection -LocalPort 8081 -ErrorAction SilentlyContinue) { 'PORT-USED'; Get-NetTCPConnection -LocalPort 8081 | Select-Object LocalAddress,LocalPort,State,OwningProcess | Format-Table } else { 'PORT-FREE' }

Push-Location 'c:\Users\PC\OneDrive\Desktop\Git\Prop-Ai\backend'; & 'C:\Program Files\Apache\apache-maven-3.9.16\bin\mvn.cmd' spring-boot:run; Pop-Location




Git feature branches
main
develop
feature/property-api
feature/chat-service
feature/auth
feature/whatsapp