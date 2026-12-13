# Chay bang PowerShell "Run as Administrator".
# Thay cho SQL Server Configuration Manager: bat TCP/IP, dat IPAll TCP Port = 14333,
# bat SQL Server and Windows Authentication (Mixed Mode) cho instance MSSQLSERVER, roi khoi dong lai dich vu.
$inst = 'MSSQL16.MSSQLSERVER'
$base = "HKLM:\SOFTWARE\Microsoft\Microsoft SQL Server\$inst\MSSQLServer"
Set-ItemProperty "$base\SuperSocketNetLib\Tcp" -Name Enabled -Value 1
Set-ItemProperty "$base\SuperSocketNetLib\Tcp\IPAll" -Name TcpPort -Value '14333'
Set-ItemProperty "$base\SuperSocketNetLib\Tcp\IPAll" -Name TcpDynamicPorts -Value ''
Set-ItemProperty $base -Name LoginMode -Value 2
Restart-Service -Name MSSQLSERVER -Force
Start-Sleep -Seconds 5
Get-Service MSSQLSERVER | Format-Table Name, Status
Get-NetTCPConnection -State Listen -LocalPort 14333 | Format-Table LocalAddress, LocalPort
