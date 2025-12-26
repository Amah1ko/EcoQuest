# EcoQuest API Verification Script

$baseUrl = "http://localhost:8080"

# 1. Create User
Write-Host "Creating User..."
$userBody = @{
    username = "eco_warrior"
    email = "warrior@eco.com"
} | ConvertTo-Json
$userResponse = Invoke-RestMethod -Uri "$baseUrl/users" -Method Post -Body $userBody -ContentType "application/json"
Write-Host "User Created: $($userResponse.username) (ID: $($userResponse.id))"

# 2. Create Quest
Write-Host "`nCreating Quest..."
$questBody = @{
    title = "Clean the Park"
    description = "Remove litter from Central Park"
    difficultyLevel = 2
    impactScore = 100
} | ConvertTo-Json
$questResponse = Invoke-RestMethod -Uri "$baseUrl/quests" -Method Post -Body $questBody -ContentType "application/json"
Write-Host "Quest Created: $($questResponse.title) (ID: $($questResponse.id))"

# 3. Join Quest
Write-Host "`nJoining Quest..."
$participationResponse = Invoke-RestMethod -Uri "$baseUrl/quests/$($questResponse.id)/join?userId=$($userResponse.id)" -Method Post
Write-Host "Joined Quest. Status: $($participationResponse.status) (ID: $($participationResponse.id))"

# 4. Progress Quest (Joined -> InProgress)
Write-Host "`nProgressing Quest (Start)..."
$pId = $participationResponse.id
$pResponse1 = Invoke-RestMethod -Uri "$baseUrl/participations/$pId/progress" -Method Post
Write-Host "Status: $($pResponse1.status)"

# 5. Progress Quest (InProgress -> Completed)
Write-Host "`nProgressing Quest (Finish)..."
$pResponse2 = Invoke-RestMethod -Uri "$baseUrl/participations/$pId/progress" -Method Post
Write-Host "Status: $($pResponse2.status)"

# 6. Verify Quest (Completed -> Verified + Points/Badge)
Write-Host "`nVerifying Quest..."
$pResponse3 = Invoke-RestMethod -Uri "$baseUrl/participations/$pId/verify" -Method Post
Write-Host "Status: $($pResponse3.status)"

# 7. Check User Points and Badges
Write-Host "`nChecking User Stats..."
$finalUser = Invoke-RestMethod -Uri "$baseUrl/users/$($userResponse.id)" -Method Get
Write-Host "User Points: $($finalUser.points)"
Write-Host "User Badges: $($finalUser.badges -join ', ')"

if ($finalUser.points -gt 0) {
    Write-Host "`nSUCCESS: Verification Complete!" -ForegroundColor Green
} else {
    Write-Host "`nFAILURE: Points not updated." -ForegroundColor Red
}
