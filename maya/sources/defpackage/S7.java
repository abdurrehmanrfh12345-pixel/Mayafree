package defpackage;

/* loaded from: classes.dex */
public enum S7 {
    /* JADX INFO: Fake field, exist only in values array */
    EF7("OpenRouter", "https://openrouter.ai/api/v1", "", "deepseek/deepseek-v4.1-flash"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("DeepSeek", "https://api.deepseek.com/v1", "deepseek-chat", "deepseek-chat"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Gemini", "https://generativelanguage.googleapis.com/v1beta/openai", "gemini-3.5-flash-lite", "gemini-3.5-flash-lite"),
    /* JADX INFO: Fake field, exist only in values array */
    EF3("Groq", "https://api.groq.com/openai/v1", "llama-3.3-70b-versatile", "llama-3.3-70b-versatile"),
    /* JADX INFO: Fake field, exist only in values array */
    EF4("OpenAI", "https://api.openai.com/v1", "gpt-4o-mini", "gpt-4o-mini"),
    R("Maya Agentic Plan", "maya-plan://agentic", "deepseek-flash", "DeepSeek flash");

    public final String N;
    public final String O;
    public final String P;
    public final String Q;

    S7(String str, String str2, String str3, String str4) {
        this.N = str;
        this.O = str2;
        this.P = str3;
        this.Q = str4;
    }
}
