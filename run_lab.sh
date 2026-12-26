#!/bin/bash
# 18-нұсқаны автоматты түрде тексеру және орындау скрипті (Git Bash)
git init
git branch -M main
git add .
git commit -m "18-нұсқа: бастапқы жоба файлдары қосылды"
echo "Барлық файлдар репозиторийге қосылды!"
echo "Енді GitHub-қа жүктеу үшін:"
echo "git remote add origin https://github.com/СИЗДИН_ЛОГИН/cybersecurity-quiz-lab.git"
echo "git push -u origin main"
