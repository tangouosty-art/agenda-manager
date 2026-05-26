$m2_path = "$env:USERPROFILE\.m2\repository\org\openjfx"

Write-Host "Creation des dossiers..." -ForegroundColor Yellow
New-Item -ItemType Directory -Force -Path "$m2_path\javafx-controls\17.0.6" | Out-Null
New-Item -ItemType Directory -Force -Path "$m2_path\javafx-graphics\17.0.6" | Out-Null
New-Item -ItemType Directory -Force -Path "$m2_path\javafx-base\17.0.6" | Out-Null
New-Item -ItemType Directory -Force -Path "$m2_path\javafx-fxml\17.0.6" | Out-Null

Write-Host "Telechargement des JARs JavaFX..." -ForegroundColor Yellow

$base_url = "https://repo1.maven.org/maven2/org/openjfx"

Invoke-WebRequest -Uri "$base_url/javafx-controls/17.0.6/javafx-controls-17.0.6.jar" -OutFile "$m2_path\javafx-controls\17.0.6\javafx-controls-17.0.6.jar"
Write-Host "OK: javafx-controls" -ForegroundColor Green

Invoke-WebRequest -Uri "$base_url/javafx-graphics/17.0.6/javafx-graphics-17.0.6.jar" -OutFile "$m2_path\javafx-graphics\17.0.6\javafx-graphics-17.0.6.jar"
Write-Host "OK: javafx-graphics" -ForegroundColor Green

Invoke-WebRequest -Uri "$base_url/javafx-base/17.0.6/javafx-base-17.0.6.jar" -OutFile "$m2_path\javafx-base\17.0.6\javafx-base-17.0.6.jar"
Write-Host "OK: javafx-base" -ForegroundColor Green

Invoke-WebRequest -Uri "$base_url/javafx-fxml/17.0.6/javafx-fxml-17.0.6.jar" -OutFile "$m2_path\javafx-fxml\17.0.6\javafx-fxml-17.0.6.jar"
Write-Host "OK: javafx-fxml" -ForegroundColor Green

Write-Host ""
Write-Host "SUCCES! Les JARs JavaFX ont ete telecharges." -ForegroundColor Green
Write-Host ""
Write-Host "Vous pouvez maintenant executer: mvn clean package" -ForegroundColor Cyan
