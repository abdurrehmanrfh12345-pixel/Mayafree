package defpackage;

import java.util.List;

/* renamed from: Zh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC2630Zh0 {
    NORMAL("normal", TK.m("normal", "neutral"), null),
    /* JADX INFO: Fake field, exist only in values array */
    KHUSH("khush", TK.m("khush", "happy"), "[happy]"),
    CUTE("cute", TK.m("cute", "shy"), "[playful, softly]"),
    PYAAR("pyaar", TK.m("pyaar", "love"), "[softly, lovingly]"),
    /* JADX INFO: Fake field, exist only in values array */
    UDAAS("udaas", TK.m("udaas", "sad"), "[sad]"),
    RONA("rona", TK.m("rona", "sad"), "[crying]"),
    KHUSHI_KE_AANSU("khushi_ke_aansu", TK.m("khushi_ke_aansu", "love"), "[happy tears]"),
    NARAZ("naraz", TK.m("naraz", "sulk", "sad"), "[sulking, let down]"),
    GUSSA("gussa", TK.m("gussa", "angry"), "[mad]"),
    JHAGDA("jhagda", TK.m("jhagda", "gussa", "angry"), "[mad, snappy]"),
    DAANTNA("daantna", TK.m("daantna", "gussa", "angry"), "[shouts, mad]"),
    /* JADX INFO: Fake field, exist only in values array */
    PHUSPHUS("phusphus", TK.m("phusphus", "whisper"), "[whispers]"),
    MASTI("masti", TK.m("masti", "tease"), "[playful]"),
    NARAM("naram", TK.m("naram", "calm"), "[softly]");

    public static final C8356wZ2 Q = new C8356wZ2(29);
    public final String N;
    public final List O;
    public final String P;

    EnumC2630Zh0(String str, List list, String str2) {
        this.N = str;
        this.O = list;
        this.P = str2;
    }
}
