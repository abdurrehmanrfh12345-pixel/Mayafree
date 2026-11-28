package defpackage;

import java.util.Map;

/* renamed from: Xl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2439Xl1 extends AbstractC5295kK0 {
    public final String c;
    public final String d = "meta-llama/llama-3.3-70b-instruct";
    public final String e = "https://openrouter.ai/api/v1/chat/completions";
    public final Map f = CP0.f(new C1727Qp1("HTTP-Referer", "https://getmaya.online"), new C1727Qp1("X-Title", "Maya Android"));

    public C2439Xl1(String str) {
        this.c = str;
    }

    @Override // defpackage.AbstractC5295kK0
    public final String c() {
        return this.c;
    }

    @Override // defpackage.AbstractC5295kK0
    public final String d() {
        return this.e;
    }

    @Override // defpackage.AbstractC5295kK0
    public final Map e() {
        return this.f;
    }

    @Override // defpackage.AbstractC5295kK0
    public final String g() {
        return this.d;
    }
}
