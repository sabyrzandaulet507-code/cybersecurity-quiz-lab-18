# 18-нұсқа: Киберқауіпсіздік платформасы — тесттер (VS Code + GitHub)

## 1. GitHub репозиторийін ашу
1. https://github.com сайтына кіріп, **`cybersecurity-quiz-lab`** деген жаңа бос репозиторий ашыңыз (*Add a README file* белгісін қоймаңыз).
2. Шыққан сілтемені көшіріп алыңыз.

## 2. VS Code терминалында орындалатын командалар

### Дайындық
```bash
git init
git branch -M main
```

### 1-тапсырма: `Question` класы
- `main`: бастапқы `Question.java` коммиттеу.
- `feature/question-validation`: `text` өрісіне 500 таңбалық шектеу қосу.
- `feature/question-difficulty`: `difficulty` өрісін қосу.
- `main`: екеуін `git merge` арқылы біріктіріп, қақтығысты шешу.

### 2-тапсырма: `QuizService.java`
- `feature/check-answer`: `checkAnswer()` әдісін қосу.
- `feature/calculate-score`: `calculateScore()` әдісін қосу.
- `main`: екеуін біріктіру.

### 3-тапсырма: `evaluateAnswer()` қақтығысын шешу
- `feature/ignore-case`: `equalsIgnoreCase()` қолдану.
- `feature/normalize-spaces`: `trim().replaceAll("\\s+", " ")` қолдану.
- **Шешім:** алдымен екі жолдың артық бос орындарын алып тастап, сосын `equalsIgnoreCase()` арқылы салыстыру.

### 4-тапсырма: `QuestionType` enum
- `feature/question-type`: `SINGLE_CHOICE`, `MULTIPLE_CHOICE`, `TRUE_FALSE` мәндерін қосу.
- `main`: біріктіру.

### 5-тапсырма: `threat-model.png`
- `feature/remove-diagram`: файлды жою (`git rm threat-model.png`).
- `feature/update-diagram`: файлға жаңа қауіп (Phishing Threat) қосу.
- **Шешім:** Диаграмма жобаға қажет болғандықтан, жаңартылған нұсқаны сақтау (`git add threat-model.png`).
- **Стратегия:** Болашақта бинарлық қақтығысты болдырмау үшін диаграммаларды мәтіндік форматта (Mermaid/PlantUML) немесе Git LFS арқылы сақтау ұсынылады.

## 3. GitHub-қа жүктеу (Push)
```bash
git remote add origin https://github.com/СИЗДИН_ЛОГИН/cybersecurity-quiz-lab.git
git push -u origin main
git push --all origin
```
