package com.google.crypto.tink;

import defpackage.AbstractC5894mj;
import java.security.GeneralSecurityException;

/* loaded from: classes2.dex */
public final class KeyTemplates {
    private KeyTemplates() {
    }

    public static KeyTemplate get(String str) {
        KeyTemplate keyTemplate = Registry.keyTemplateMap().get(str);
        if (keyTemplate != null) {
            return keyTemplate;
        }
        throw new GeneralSecurityException(AbstractC5894mj.s("cannot find key template: ", str));
    }
}
