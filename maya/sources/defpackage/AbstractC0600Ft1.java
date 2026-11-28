package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: Ft1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0600Ft1 {
    public static final List a = TK.m(new C7935ut1(EnumC0392Dt1.Q, "Maya", 1, Collections.singletonList("maya"), "the default; female, warm"), new C7935ut1(EnumC0392Dt1.R, "Friday", 1, TK.m("friday", "pro maya", "professional", "study mode", "study", "pro"), "a professional female assistant who calls the user Sir"), new C7935ut1(EnumC0392Dt1.S, "Venom", 2, TK.m("venom", "वेनम", "विनोम", "symbiote"), "a deep male symbiote"), new C7935ut1(EnumC0392Dt1.T, "Jarvis", 2, TK.m("jarvis", "जार्विस", "work mode", "work", "office"), "a male machine for work: calm, brief, no small talk"));

    public static C7935ut1 a(EnumC0392Dt1 enumC0392Dt1) {
        for (C7935ut1 c7935ut1 : a) {
            if (c7935ut1.a == enumC0392Dt1) {
                return c7935ut1;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static boolean b(EnumC0392Dt1 enumC0392Dt1) {
        return a(enumC0392Dt1).c == 1;
    }
}
