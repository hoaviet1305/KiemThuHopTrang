const { submitQuiz, submitLab } = require('../../main/resources/static/js/app.js');

function quizDom(maTN = 401) {
  document.body.innerHTML = `
    <input type="radio" name="quiz_${maTN}" value="502" checked>
    <div id="quiz_fb_${maTN}" class="feedback-box"></div>`;
  return maTN;
}

function labDom(maTH = 201) {
  document.body.innerHTML = `
    <textarea id="lab_editor_${maTH}">SELECT 1;</textarea>
    <div id="lab_fb_${maTH}" class="feedback-box"></div>`;
  return maTH;
}

describe('U12 - submitQuiz WB-JQ01..WB-JQ11', () => {
  test('WB-JQ01: no selected answer', async () => {
    document.body.innerHTML = '<div id="quiz_fb_401" class="feedback-box"></div>'; global.fetch = jest.fn();
    await submitQuiz(401);
    expect(document.getElementById('quiz_fb_401').textContent).toContain('Vui lòng chọn');
    expect(global.fetch).not.toHaveBeenCalled();
  });

  test('WB-JQ02: fetch reject', async () => {
    quizDom(); global.fetch = jest.fn().mockRejectedValue(new Error('network'));
    await submitQuiz(401);
    expect(document.getElementById('quiz_fb_401').textContent).toBe('Không thể kết nối tới máy chủ.');
  });

  test('WB-JQ03: JSON parse error', async () => {
    quizDom(); global.fetch = jest.fn().mockResolvedValue({ json: jest.fn().mockRejectedValue(new Error('json')) });
    await submitQuiz(401);
    expect(document.getElementById('quiz_fb_401').textContent).toBe('Không thể kết nối tới máy chủ.');
  });

  test('WB-JQ04: ok false with message', async () => {
    quizDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: false, message: 'Mã đáp án không hợp lệ' }) });
    await submitQuiz(401);
    expect(document.getElementById('quiz_fb_401').textContent).toBe('Mã đáp án không hợp lệ');
  });

  test('WB-JQ05: ok false without message', async () => {
    quizDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: false }) });
    await submitQuiz(401);
    expect(document.getElementById('quiz_fb_401').textContent).toBe('Có lỗi xảy ra.');
  });

  test('WB-JQ06: correct with explanation', async () => {
    quizDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: true, correct: true, explanation: 'Vì…' }) });
    await submitQuiz(401);
    expect(document.getElementById('quiz_fb_401').innerHTML).toContain('Chính xác');
  });

  test('WB-JQ07: correct empty explanation', async () => {
    quizDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: true, correct: true, explanation: '' }) });
    await submitQuiz(401);
    expect(document.getElementById('quiz_fb_401').innerHTML).not.toContain('undefined');
  });

  test('WB-JQ08: incorrect with explanation', async () => {
    quizDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: true, correct: false, explanation: 'Giải thích' }) });
    await submitQuiz(401);
    expect(document.getElementById('quiz_fb_401').innerHTML).toContain('Chưa chính xác');
  });

  test('WB-JQ09: incorrect null explanation', async () => {
    quizDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: true, correct: false, explanation: null }) });
    await submitQuiz(401);
    expect(document.getElementById('quiz_fb_401').innerHTML).toContain('Hãy thử lại nhé');
  });

  test('WB-JQ10: fetch receives integer maDA', async () => {
    quizDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: true, correct: true }) });
    await submitQuiz(401);
    const call = global.fetch.mock.calls[0];
    expect(call[0]).toBe('/api/quiz/check');
    expect(JSON.parse(call[1].body)).toEqual({ maDA: 502 });
  });

  test('WB-JQ11 [DEF-02]: malicious explanation executes innerHTML script', async () => {
    quizDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: true, correct: true, explanation: '<img src=x onerror=window.qhvXss=true>' }) });
    await submitQuiz(401);
    expect(document.getElementById('quiz_fb_401').querySelector('img')).not.toBeNull();
  });
});

describe('U13 - submitLab WB-JL01..WB-JL09', () => {
  test('WB-JL01: fetch reject', async () => {
    labDom(); global.fetch = jest.fn().mockRejectedValue(new Error('network'));
    await submitLab(201);
    expect(document.getElementById('lab_fb_201').textContent).toBe('Không thể kết nối tới máy chủ.');
  });

  test('WB-JL02: not found message', async () => {
    labDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: false, message: 'Không tìm thấy bài thực hành với mã 9' }) });
    await submitLab(201);
    expect(document.getElementById('lab_fb_201').textContent).toContain('Không tìm thấy');
  });

  test('WB-JL03: ok false default message', async () => {
    labDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: false }) });
    await submitLab(201);
    expect(document.getElementById('lab_fb_201').textContent).toBe('Có lỗi xảy ra.');
  });

  test('WB-JL04: correct response', async () => {
    labDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: true, correct: true, message: 'Chính xác! …' }) });
    await submitLab(201);
    expect(document.getElementById('lab_fb_201').innerHTML).toContain('Xuất sắc');
  });

  test('WB-JL05: incorrect with hint', async () => {
    labDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: true, correct: false, message: 'Chưa chính xác…', hint: 'Dùng dấu *' }) });
    await submitLab(201);
    expect(document.getElementById('lab_fb_201').innerHTML).toContain('Gợi ý: Dùng dấu *');
  });

  test('WB-JL06: incorrect no hint', async () => {
    labDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: true, correct: false, message: 'Chưa chính xác…', hint: null }) });
    await submitLab(201);
    expect(document.getElementById('lab_fb_201').innerHTML).not.toContain('Gợi ý');
  });

  test('WB-JL07: fetch receives maTH and answer', async () => {
    labDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: true, correct: true, message: 'OK' }) });
    await submitLab(201);
    const call = global.fetch.mock.calls[0];
    expect(JSON.parse(call[1].body)).toEqual({ maTH: 201, answer: 'SELECT 1;' });
  });

  test('WB-JL08: missing editor is caught', async () => {
    document.body.innerHTML = '<div id="lab_fb_201"></div>'; global.fetch = jest.fn();
    await submitLab(201);
    expect(document.getElementById('lab_fb_201').textContent).toBe('Không thể kết nối tới máy chủ.');
  });

  test('WB-JL09 [DEF-02]: malicious hint creates img element', async () => {
    labDom(); global.fetch = jest.fn().mockResolvedValue({ json: async () => ({ ok: true, correct: false, message: 'Sai', hint: '<img src=x onerror=window.qhvXss=true>' }) });
    await submitLab(201);
    expect(document.getElementById('lab_fb_201').querySelector('img')).not.toBeNull();
  });
});
