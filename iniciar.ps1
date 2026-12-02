
Write-Host "======================================"
Write-Host " Backend Pasteleria Mil Sabores"
Write-Host "======================================"

Set-Location $PSScriptRoot

# Solicitar contraseña de MySQL
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "Contraseña MySQL" -AsSecureString)).Password

# Generar clave JWT
$bytes = New-Object byte[] 32
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($bytes)
$env:JWT_SECRET = [Convert]::ToBase64String($bytes)
$rng.Dispose()

Write-Host "Configuracion completada."
Write-Host "Iniciando servidor en puerto 8080..."

# Ejecutar Spring Boot
.\mvnw.cmd spring-boot:run
