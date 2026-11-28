package defpackage;

/* renamed from: sI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7285sI {
    public static final C6534pH1 a = new C6534pH1("<(head|body|style|script|header|nav|main|section|article|aside|footer|form|table)\\b", EnumC6784qH1.IGNORE_CASE);
    public static final C6534pH1 b = new C6534pH1("<([a-zA-Z][a-zA-Z0-9-]*)[^>]*\\bid\\s*=\\s*[\"']([^\"']{1,60})[\"']");
    public static final C6534pH1 c = new C6534pH1("<([a-zA-Z][a-zA-Z0-9-]*)[^>]*\\bclass\\s*=\\s*[\"']([^\"']{1,80})[\"']");
    public static final C6534pH1 d = new C6534pH1("^\\s{0,8}(?:export\\s+)?(?:async\\s+)?function\\s+([A-Za-z_$][A-Za-z0-9_$]{0,60})");
    public static final C6534pH1 e = new C6534pH1("^\\s{0,8}(?:export\\s+)?(?:const|let|var)\\s+([A-Za-z_$][A-Za-z0-9_$]{0,60})\\s*=\\s*(?:async\\s*)?\\(");
    public static final C6534pH1 f = new C6534pH1("^\\s{0,8}(?:(?:public|private|internal|protected|open|abstract|final|static|suspend|export|default)\\s+){0,4}(class|interface|object|fun|def|struct|enum)\\s+([A-Za-z_][A-Za-z0-9_]{0,60})");
    public static final C6534pH1 g = new C6534pH1("^\\s{0,4}([.#:@a-zA-Z][^\\{\\}\\n]{0,100}?)\\s*\\{\\s*$");
}
