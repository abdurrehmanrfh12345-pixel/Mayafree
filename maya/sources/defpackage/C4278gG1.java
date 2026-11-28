package defpackage;

import java.util.Collections;
import java.util.List;

/* renamed from: gG1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4278gG1 {
    public static final C4278gG1 h = new C4278gG1(new C5491l62(EnumC7197rw1.Q, 3, "com.instagram.share.handleractivity.ReelShareHandlerActivity", 1, TK.m("share_button", "Share"), null, Collections.singletonList("caption_input_text_view"), false, TK.m("share_button", "caption_input_text_view"), 160), "clips_right_action_button", "Next", "caption_input_text_view", "Write a caption", "share_button", "Share");
    public static final C4278gG1 i = new C4278gG1(new C5491l62(EnumC7197rw1.R, 3, "com.facebook.inspiration.fbshorts.shareintent.InpirationFbShortsShareAlias", 1, TK.m("Share now", "Share", "Post", "Share reel", "Publish"), null, null, false, H30.N, 224), "", "", "", "", "", "");
    public static final List j = TK.m("story", "stories", "direct", "message", "chat", "group", "camera");
    public final C5491l62 a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public C4278gG1(C5491l62 c5491l62, String str, String str2, String str3, String str4, String str5, String str6) {
        this.a = c5491l62;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }

    public final boolean a() {
        return this.b.length() > 0 && this.f.length() > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4278gG1)) {
            return false;
        }
        C4278gG1 c4278gG1 = (C4278gG1) obj;
        return TX2.b(this.a, c4278gG1.a) && "Reels".equals("Reels") && TX2.b(this.b, c4278gG1.b) && TX2.b(this.c, c4278gG1.c) && TX2.b(this.d, c4278gG1.d) && TX2.b(this.e, c4278gG1.e) && TX2.b(this.f, c4278gG1.f) && TX2.b(this.g, c4278gG1.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(((this.a.hashCode() * 31) + 78838137) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReelRoute(target=");
        sb.append(this.a);
        sb.append(", chooserRow=Reels, nextId=");
        sb.append(this.b);
        sb.append(", nextLabel=");
        sb.append(this.c);
        sb.append(", captionId=");
        sb.append(this.d);
        sb.append(", captionLabel=");
        sb.append(this.e);
        sb.append(", shareId=");
        sb.append(this.f);
        sb.append(", shareLabel=");
        return AbstractC6454oy.g(sb, this.g, ")");
    }
}
