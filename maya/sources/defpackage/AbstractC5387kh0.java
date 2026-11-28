package defpackage;

import java.util.List;
import java.util.Set;

/* renamed from: kh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5387kh0 {
    public static final List b = TK.m("api_key_invalid", "api key not valid", "api key expired", "api_key_expired", "api key is invalid");
    public static final List c = TK.m("not found", "is not supported for generatecontent", "call listmodels", "unknown model", "does not exist", "no longer available", "has been deprecated", "was deprecated", "has been shut down", "is not available");
    public static final Set d = AbstractC7835uU1.h("SAFETY", "PROHIBITED_CONTENT", "BLOCKLIST", "SPII", "IMAGE_SAFETY");
    public static final C6534pH1 e = new C6534pH1("\"promptTokenCount\"\\s*:\\s*(\\d+)");
    public final EnumC3257cC a;

    public AbstractC5387kh0(EnumC3257cC enumC3257cC) {
        this.a = enumC3257cC;
    }

    public final String a() {
        if (this instanceof C3132bh0) {
            C3132bh0 c3132bh0 = (C3132bh0) this;
            Object obj = c3132bh0.f;
            if (obj == null) {
                obj = "-";
            }
            Object obj2 = c3132bh0.g;
            return "kind=MINUTE_QUOTA retryMs=" + obj + " limit=" + (obj2 != null ? obj2 : "-");
        }
        if (this instanceof C2626Zg0) {
            Object obj3 = ((C2626Zg0) this).f;
            return "kind=DAY_QUOTA limit=" + (obj3 != null ? obj3 : "-");
        }
        if (this instanceof C4886ih0) {
            C4886ih0 c4886ih0 = (C4886ih0) this;
            Object obj4 = c4886ih0.f;
            if (obj4 == null) {
                obj4 = "-";
            }
            Object obj5 = c4886ih0.g;
            return "kind=TOKEN_QUOTA retryMs=" + obj4 + " limit=" + (obj5 != null ? obj5 : "-");
        }
        if (this instanceof C5136jh0) {
            Object obj6 = ((C5136jh0) this).f;
            return "kind=UNKNOWN_QUOTA retryMs=" + (obj6 != null ? obj6 : "-");
        }
        if (this instanceof C4134fh0) {
            return "kind=OVERLOAD http=" + ((C4134fh0) this).f;
        }
        if (this instanceof C4636hh0) {
            C4636hh0 c4636hh0 = (C4636hh0) this;
            return "kind=SLOW firstByte=" + c4636hh0.f + " afterMs=" + c4636hh0.g;
        }
        if (this instanceof C2881ah0) {
            return "kind=KEY_REFUSED http=" + ((C2881ah0) this).f;
        }
        if (this instanceof C3382ch0) {
            C3382ch0 c3382ch0 = (C3382ch0) this;
            return "kind=MODEL_GONE http=" + c3382ch0.f + " notOnTier=" + c3382ch0.g;
        }
        if (this instanceof C4385gh0) {
            return "kind=SAFETY reason=" + ((C4385gh0) this).f;
        }
        if (this instanceof C3633dh0) {
            return "kind=NETWORK cause=".concat(AbstractC1564Pa2.p0(60, ((C3633dh0) this).f));
        }
        if (!(this instanceof C3883eh0)) {
            throw new RuntimeException();
        }
        return "kind=OTHER http=" + ((C3883eh0) this).f;
    }
}
