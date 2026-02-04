# safebotapp
# 🛡️ Sanjeevani-AI (SafeBot)

**Offline Suicide Risk Detection & Empathetic Support System for Code-Mixed Indian Languages**

Developed by **Krishna Koushik**
Vellore Institute of Technology

---

## 📘 Overview

**Sanjeevani-AI (SafeBot)** is a **privacy-first, fully offline mental health assistant** designed to **passively detect suicide risk** from text notifications and provide **empathetic chatbot-based intervention**.

The system targets **code-mixed Indian languages** such as:

* **Tenglish** (Telugu + English)
* **Tanglish** (Tamil + English)
* **Hinglish** (Hindi + English)

SafeBot operates **entirely on-device**, without cloud processing, ensuring **data privacy, instant inference, and real-time response**, even in low-resource environments.

---

## 🎯 Key Objectives

* Early detection of suicidal ideation from everyday text messages
* Support multilingual and code-mixed language usage common in India
* Preserve **user privacy** through offline inference
* Provide **empathetic, non-judgmental intervention** when risk is detected

---

## ⚙️ System Architecture

SafeBot consists of four core components:

1. **Notification Listener Service (Android)**

   * Passively monitors incoming notifications from messaging and social apps
   * Extracts text content locally (with user consent)

2. **Text Preprocessing & Linguistic Pipeline**

   * Cleans text (URLs, noise, symbols)
   * Handles romanized and code-mixed tokens

3. **Suicide Risk Detection Model**

   * Fine-tuned **IndicBERT** transformer
   * Binary classification: *Suicidal* / *Non-Suicidal*
   * Runs via **PyTorch Lite (TorchScript)** on device

4. **Empathetic Chatbot Intervention Module**

   * Triggered when risk score exceeds threshold (0.5)
   * Provides supportive dialogue and crisis guidance
   * Escalates responsibly without replacing professionals

---

## 🧠 Model Details

* **Base Model:** IndicBERT

* **Languages:** Tenglish, Tanglish, Hinglish

* **Training Strategy:**

  * Synthetic data generation using LLMs
  * Transliteration + translation from regional corpora
  * Data augmentation (paraphrasing, synonym replacement)

* **Optimization:**

  * Dynamic quantization
  * TorchScript export
  * ~40% memory reduction

---

## 📊 Performance Metrics

Evaluated on code-mixed validation datasets:

* **Accuracy:** 88.9%
* **Precision:** 0.78
* **Recall:** 0.92 (Suicidal class)
* **F1-Score:** 0.89
* **ROC-AUC:** 0.96
* **Average Inference Latency:** ~180 ms (mid-tier Android device)

The system prioritizes **high recall** to minimize dangerous false negatives.

---

## 🔐 Privacy by Design

SafeBot is built with strict privacy guarantees:

* ✔️ **100% offline inference**
* ✔️ No cloud APIs or external servers
* ✔️ Notification text deleted immediately after prediction
* ✔️ No conversation logs stored
* ✔️ User consent required for notification access

This makes Sanjeevani-AI suitable for **sensitive mental-health contexts**.

---

## 📱 App Workflow

1. Incoming notification detected
2. Text extracted locally
3. On-device IndicBERT inference
4. Risk score computed
5. If high risk:

   * SafeBot alert notification
   * Empathetic chatbot engagement
6. Optional escalation to helplines or professional resources

All steps occur **entirely on the user’s device**.

---

## 🧩 Tech Stack

**Machine Learning**

* Python
* IndicBERT
* PyTorch
* PyTorch Lite (TorchScript)

**Mobile**

* Kotlin
* Android NotificationListenerService
* Android Jetpack Compose

**NLP**

* WordPiece tokenization
* Code-mixed text handling

---

## 🚧 Challenges

* High false positives due to Out-Of-Vocabulary tokens in fast code-mixed speech
* Vocabulary limitations in low-resource languages
* Balancing sensitivity with over-intervention
* Ethical constraints in automated mental-health systems

---

## 🚀 Future Enhancements

* Larger multilingual corpora to reduce OOV errors
* Federated fine-tuning for privacy-preserving learning
* Multimodal risk signals (screen time, app usage patterns)
* Severity-based risk scoring (low / medium / high)
* Clinical validation at scale

---

## 🧾 Author

**Krishna Koushik**
Integrated M.Tech – Computer Science
Vellore Institute of Technology

📧 [krishna.koushik2022a@vitstudent.ac.in](mailto:krishna.koushik2022a@vitstudent.ac.in)

---

## ⚠️ Disclaimer

SafeBot is **not a replacement for professional mental-health care**.
It is designed as a **supportive, early-warning system** that encourages users to seek appropriate help when needed.


