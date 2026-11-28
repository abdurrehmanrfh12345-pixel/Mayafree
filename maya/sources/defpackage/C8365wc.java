package defpackage;

import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: wc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8365wc {
    public final XmlPullParser a;
    public int b = 0;
    public final C7700tx0 c = new C7700tx0(12);

    public C8365wc(XmlResourceParser xmlResourceParser) {
        this.a = xmlResourceParser;
    }

    public final float a(TypedArray typedArray, String str, int i, float f) {
        if (AbstractC5821mQ2.d(this.a, str)) {
            f = typedArray.getFloat(i, f);
        }
        b(typedArray.getChangingConfigurations());
        return f;
    }

    public final void b(int i) {
        this.b = i | this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8365wc)) {
            return false;
        }
        C8365wc c8365wc = (C8365wc) obj;
        return TX2.b(this.a, c8365wc.a) && this.b == c8365wc.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb.append(this.a);
        sb.append(", config=");
        return AbstractC5894mj.l(sb, this.b, ')');
    }
}
