package defpackage;

import java.util.Collections;
import java.util.List;

/* renamed from: l62, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5491l62 {
    public static final List j;
    public static final List k;
    public final EnumC7197rw1 a;
    public final int b;
    public final String c;
    public final int d;
    public final List e;
    public final List f;
    public final List g;
    public final boolean h;
    public final List i;

    static {
        EnumC7197rw1 enumC7197rw1 = EnumC7197rw1.Q;
        C5491l62 c5491l62 = new C5491l62(enumC7197rw1, 1, "com.instagram.share.handleractivity.StoryShareHandlerActivity", 1, Collections.singletonList("your_story_share_shortcut_button"), null, Collections.singletonList("add_caption_textview"), false, TK.m("your_story_share_shortcut_button", "quick_capture_root_container"), 160);
        C5491l62 c5491l622 = new C5491l62(enumC7197rw1, 2, null, 2, H30.N, null, null, false, TK.m("next_button_textview", "croptype_toggle_button"), 224);
        EnumC7197rw1 enumC7197rw12 = EnumC7197rw1.R;
        j = TK.m(c5491l62, c5491l622, new C5491l62(enumC7197rw12, 1, "com.facebook.inspiration.platformsharing.activity.InpirationCameraShareDefaultAlias", 1, TK.m("Share", "Share now", "Share story"), Collections.singletonList("Remove song"), null, false, TK.m("Share", "Discard photo"), 192), new C5491l62(enumC7197rw12, 2, "com.facebook.composer.shareintent.ImplicitShareIntentHandlerDefaultAlias", 1, Collections.singletonList("Next"), null, null, true, TK.m("Next", "Remove photo"), 96));
        k = TK.m("Accounts Center", "Close Friends", "Share to", "Public", "Share to Threads.", "Boost", "Add music", "Music");
    }

    public C5491l62(EnumC7197rw1 enumC7197rw1, int i, String str, int i2, List list, List list2, List list3, boolean z, List list4, int i3) {
        int i4 = i3 & 32;
        H30 h30 = H30.N;
        list2 = i4 != 0 ? h30 : list2;
        list3 = (i3 & 64) != 0 ? h30 : list3;
        z = (i3 & 128) != 0 ? false : z;
        this.a = enumC7197rw1;
        this.b = i;
        this.c = str;
        this.d = i2;
        this.e = list;
        this.f = list2;
        this.g = list3;
        this.h = z;
        this.i = list4;
    }

    public final String a() {
        return AbstractC3830eU.j(this.a.O, " ", AbstractC3830eU.f(this.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5491l62)) {
            return false;
        }
        C5491l62 c5491l62 = (C5491l62) obj;
        return this.a == c5491l62.a && this.b == c5491l62.b && TX2.b(this.c, c5491l62.c) && this.d == c5491l62.d && TX2.b(this.e, c5491l62.e) && TX2.b(this.f, c5491l62.f) && TX2.b(this.g, c5491l62.g) && this.h == c5491l62.h && TX2.b(this.i, c5491l62.i);
    }

    public final int hashCode() {
        int i = AbstractC3637di0.i(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return this.i.hashCode() + AbstractC2628Zg2.h(AbstractC8232w42.d(this.g, AbstractC8232w42.d(this.f, AbstractC8232w42.d(this.e, AbstractC3637di0.i(this.d, (i + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SocialTarget(platform=");
        sb.append(this.a);
        sb.append(", destination=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "REEL" : "FEED" : "STORY");
        sb.append(", component=");
        sb.append(this.c);
        sb.append(", publish=");
        int i2 = this.d;
        sb.append(i2 != 1 ? i2 != 2 ? "null" : "HIDDEN_CONTROL" : "NAMED_CONTROL");
        sb.append(", publishSelectors=");
        sb.append(this.e);
        sb.append(", preClear=");
        sb.append(this.f);
        sb.append(", captionSelectors=");
        sb.append(this.g);
        sb.append(", captionRidesIntent=");
        sb.append(this.h);
        sb.append(", readySelectors=");
        return AbstractC5894mj.o(sb, this.i, ")");
    }
}
