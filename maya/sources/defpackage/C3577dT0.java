package defpackage;

import java.util.List;
import java.util.regex.Matcher;

/* renamed from: dT0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3577dT0 {
    public final Matcher a;
    public final CharSequence b;
    public final C3326cT0 c = new C3326cT0(this, 0);
    public C3076bT0 d;

    public C3577dT0(Matcher matcher, CharSequence charSequence) {
        this.a = matcher;
        this.b = charSequence;
    }

    public final List a() {
        if (this.d == null) {
            this.d = new C3076bT0(this);
        }
        return this.d;
    }

    public final C9204zy0 b() {
        Matcher matcher = this.a;
        return BU2.v(matcher.start(), matcher.end());
    }

    public final C3577dT0 c() {
        Matcher matcher = this.a;
        int end = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (end <= charSequence.length()) {
            return YV2.a(matcher.pattern().matcher(charSequence), end, charSequence);
        }
        return null;
    }
}
