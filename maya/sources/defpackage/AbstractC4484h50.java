package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* renamed from: h50, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4484h50 {
    public static final List a = TK.m("message", "msg", "text", "body", "content", "subject", "caption", "script", "code", "prompt", "note", "comment", "reply", "answer", "password", "pin", "otp", "token", "key", "secret", "credential");
    public static final List b = TK.m("contact", "recipient", "target", "chat", "group", "package", "activity", "query", "search", "topic", "title", "symbol", "ticker", "stock", "exchange", "domain", "site", "device", "room", "entity", "index", "position", "language", "voice", "persona", "style", "duration", "minute", "second", "hour", "count", "limit");
    public static final Set c = AbstractC7835uU1.h("id", "to", "name", "number", "app", "url", "slot", "kind", "type", "mode", "action", "state", "level", "value", "date", "time", "when", "days");

    public static String a(String str, LinkedHashMap linkedHashMap) {
        if (linkedHashMap.isEmpty()) {
            return str.concat("()");
        }
        String R = SK.R(SK.l0(linkedHashMap.entrySet(), 6), ", ", null, null, C4718i10.b0, 30);
        int size = linkedHashMap.size() - 6;
        return AbstractC3830eU.l(str, "(", R, size > 0 ? AbstractC5894mj.i(", +", size, " more") : "", ")");
    }
}
