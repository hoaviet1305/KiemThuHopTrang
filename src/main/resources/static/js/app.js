async function submitQuiz(maTN) {
  const selected = document.querySelector(`input[name="quiz_${maTN}"]:checked`);
  const fb = document.getElementById(`quiz_fb_${maTN}`);
  if (!selected) {
    fb.className = 'feedback-box error';
    fb.textContent = 'Vui lòng chọn một đáp án trước khi kiểm tra!';
    return;
  }
  try {
    const resp = await fetch('/api/quiz/check', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ maDA: parseInt(selected.value, 10) })
    });
    const data = await resp.json();
    if (!data.ok) {
      fb.className = 'feedback-box error';
      fb.textContent = data.message || 'Có lỗi xảy ra.';
      return;
    }
    if (data.correct) {
      fb.className = 'feedback-box success';
      fb.innerHTML = `<strong><i class="fa-solid fa-circle-check"></i> Chính xác!</strong> ${data.explanation || ''}`;
    } else {
      fb.className = 'feedback-box error';
      fb.innerHTML = `<strong><i class="fa-solid fa-circle-xmark"></i> Chưa chính xác!</strong> ${data.explanation || 'Hãy thử lại nhé.'}`;
    }
  } catch (err) {
    fb.className = 'feedback-box error';
    fb.textContent = 'Không thể kết nối tới máy chủ.';
  }
}

async function submitLab(maTH) {
  const editor = document.getElementById(`lab_editor_${maTH}`);
  const fb = document.getElementById(`lab_fb_${maTH}`);
  try {
    const resp = await fetch('/api/lab/check', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ maTH: maTH, answer: editor.value })
    });
    const data = await resp.json();
    if (!data.ok) {
      fb.className = 'feedback-box error';
      fb.textContent = data.message || 'Có lỗi xảy ra.';
      return;
    }
    if (data.correct) {
      fb.className = 'feedback-box success';
      fb.innerHTML = `<strong><i class="fa-solid fa-trophy"></i> Xuất sắc!</strong> ${data.message}`;
    } else {
      fb.className = 'feedback-box error';
      fb.innerHTML = `<strong><i class="fa-solid fa-triangle-exclamation"></i> ${data.message}</strong>` +
                     (data.hint ? `<br><small>Gợi ý: ${data.hint}</small>` : '');
    }
  } catch (err) {
    fb.className = 'feedback-box error';
    fb.textContent = 'Không thể kết nối tới máy chủ.';
  }
}

if (typeof module !== 'undefined') {
  module.exports = { submitQuiz, submitLab };
}
