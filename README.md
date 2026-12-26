# Киберқауіпсіздік платформасы — тесттер (18-нұсқа)

Бұл жоба Git жүйесінде тармақтармен жұмыс істеу, біріктіру (merging) және қақтығыстарды (conflicts) шешу бойынша №4 практикалық жұмыстың 18-нұсқасына арналған.

## Жоба құрылымы
- `src/Question.java` — Сұрақ моделі (мәтін ұзындығын тексеру және `difficulty` өрісі).
- `src/QuizService.java` — Тест логикасы (`checkAnswer`, `calculateScore`, `evaluateAnswer`).
- `src/QuestionType.java` — Сұрақ түрлерінің `enum` класы (`SINGLE_CHOICE`, `MULTIPLE_CHOICE`, `TRUE_FALSE`).
- `threat-model.png` — Жаңартылған қауіптер моделі (Phishing Threat).
- `instructions.md` — Git және GitHub бойынша толық командалар нұсқаулығы.
- `run_lab.sh` — Git Bash терминалында барлық 5 тапсырманы тез орындауға арналған скрипт.
