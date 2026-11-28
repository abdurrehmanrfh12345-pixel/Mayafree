package com.google.crypto.tink.jwt;

import com.google.errorprone.annotations.Immutable;
import defpackage.AA0;
import defpackage.AbstractC1815Rl1;
import defpackage.AbstractC8504xA0;
import defpackage.BA0;
import defpackage.C3537dJ0;
import defpackage.C7254sA0;
import defpackage.C9004zA0;
import defpackage.CA0;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Immutable
/* loaded from: classes2.dex */
public final class RawJwt {
    private static final long MAX_TIMESTAMP_VALUE = 253402300799L;
    private final AA0 payload;
    private final Optional<String> typeHeader;

    /* loaded from: classes2.dex */
    public static final class Builder {
        private final AA0 payload;
        private Optional<String> typeHeader;
        private boolean withoutExpiration;

        private void setTimestampClaim(String str, Instant instant) {
            long epochSecond = instant.getEpochSecond();
            if (epochSecond > RawJwt.MAX_TIMESTAMP_VALUE || epochSecond < 0) {
                throw new IllegalArgumentException(AbstractC1815Rl1.g("timestamp of claim ", str, " is out of range"));
            }
            this.payload.m(str, new CA0(Long.valueOf(epochSecond)));
        }

        public Builder addAudience(String str) {
            C7254sA0 c7254sA0;
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException("invalid string");
            }
            if (this.payload.N.containsKey("aud")) {
                AbstractC8504xA0 q = this.payload.q("aud");
                q.getClass();
                if (!(q instanceof C7254sA0)) {
                    throw new IllegalArgumentException("addAudience can't be used together with setAudience");
                }
                c7254sA0 = q.g();
            } else {
                c7254sA0 = new C7254sA0();
            }
            c7254sA0.n(str);
            this.payload.m("aud", c7254sA0);
            return this;
        }

        public Builder addBooleanClaim(String str, boolean z) {
            JwtNames.validate(str);
            this.payload.m(str, new CA0(Boolean.valueOf(z)));
            return this;
        }

        public Builder addJsonArrayClaim(String str, String str2) {
            JwtNames.validate(str);
            this.payload.m(str, JsonUtil.parseJsonArray(str2));
            return this;
        }

        public Builder addJsonObjectClaim(String str, String str2) {
            JwtNames.validate(str);
            this.payload.m(str, JsonUtil.parseJson(str2));
            return this;
        }

        public Builder addNullClaim(String str) {
            JwtNames.validate(str);
            this.payload.m(str, C9004zA0.N);
            return this;
        }

        public Builder addNumberClaim(String str, double d) {
            JwtNames.validate(str);
            this.payload.m(str, new CA0(Double.valueOf(d)));
            return this;
        }

        public Builder addStringClaim(String str, String str2) {
            if (!JsonUtil.isValidString(str2)) {
                throw new IllegalArgumentException();
            }
            JwtNames.validate(str);
            this.payload.m(str, new CA0(str2));
            return this;
        }

        public RawJwt build() {
            return new RawJwt(this);
        }

        public Builder setAudience(String str) {
            if (this.payload.N.containsKey("aud")) {
                AbstractC8504xA0 q = this.payload.q("aud");
                q.getClass();
                if (q instanceof C7254sA0) {
                    throw new IllegalArgumentException("setAudience can't be used together with setAudiences or addAudience");
                }
            }
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException("invalid string");
            }
            this.payload.m("aud", new CA0(str));
            return this;
        }

        public Builder setAudiences(List<String> list) {
            if (this.payload.N.containsKey("aud")) {
                AbstractC8504xA0 q = this.payload.q("aud");
                q.getClass();
                if (!(q instanceof C7254sA0)) {
                    throw new IllegalArgumentException("setAudiences can't be used together with setAudience");
                }
            }
            if (list.isEmpty()) {
                throw new IllegalArgumentException("audiences must not be empty");
            }
            C7254sA0 c7254sA0 = new C7254sA0();
            for (String str : list) {
                if (!JsonUtil.isValidString(str)) {
                    throw new IllegalArgumentException("invalid string");
                }
                c7254sA0.n(str);
            }
            this.payload.m("aud", c7254sA0);
            return this;
        }

        public Builder setExpiration(Instant instant) {
            setTimestampClaim("exp", instant);
            return this;
        }

        public Builder setIssuedAt(Instant instant) {
            setTimestampClaim("iat", instant);
            return this;
        }

        public Builder setIssuer(String str) {
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException();
            }
            this.payload.m("iss", new CA0(str));
            return this;
        }

        public Builder setJwtId(String str) {
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException();
            }
            this.payload.m("jti", new CA0(str));
            return this;
        }

        public Builder setNotBefore(Instant instant) {
            setTimestampClaim("nbf", instant);
            return this;
        }

        public Builder setSubject(String str) {
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException();
            }
            this.payload.m("sub", new CA0(str));
            return this;
        }

        public Builder setTypeHeader(String str) {
            this.typeHeader = Optional.of(str);
            return this;
        }

        public Builder withoutExpiration() {
            this.withoutExpiration = true;
            return this;
        }

        private Builder() {
            this.typeHeader = Optional.empty();
            this.withoutExpiration = false;
            this.payload = new AA0();
        }
    }

    public static RawJwt fromJsonPayload(Optional<String> optional, String str) {
        return new RawJwt(optional, str);
    }

    private Instant getInstant(String str) {
        if (!this.payload.N.containsKey(str)) {
            throw new JwtInvalidException(AbstractC1815Rl1.g("claim ", str, " does not exist"));
        }
        AbstractC8504xA0 q = this.payload.q(str);
        q.getClass();
        if (!(q instanceof CA0) || !(this.payload.q(str).i().N instanceof Number)) {
            throw new JwtInvalidException(AbstractC1815Rl1.g("claim ", str, " is not a timestamp"));
        }
        try {
            return Instant.ofEpochMilli((long) (this.payload.q(str).i().f() * 1000.0d));
        } catch (NumberFormatException e) {
            throw new JwtInvalidException("claim " + str + " is not a timestamp: " + e);
        }
    }

    private String getStringClaimInternal(String str) {
        if (!this.payload.N.containsKey(str)) {
            throw new JwtInvalidException(AbstractC1815Rl1.g("claim ", str, " does not exist"));
        }
        AbstractC8504xA0 q = this.payload.q(str);
        q.getClass();
        if ((q instanceof CA0) && (this.payload.q(str).i().N instanceof String)) {
            return this.payload.q(str).l();
        }
        throw new JwtInvalidException(AbstractC1815Rl1.g("claim ", str, " is not a string"));
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    private void validateAudienceClaim() {
        if (this.payload.N.containsKey("aud")) {
            AbstractC8504xA0 q = this.payload.q("aud");
            q.getClass();
            if (!((q instanceof CA0) && (this.payload.q("aud").i().N instanceof String)) && getAudiences().size() < 1) {
                throw new JwtInvalidException("invalid JWT payload: claim aud is present but empty.");
            }
        }
    }

    private void validateStringClaim(String str) {
        if (this.payload.N.containsKey(str)) {
            AbstractC8504xA0 q = this.payload.q(str);
            q.getClass();
            if (!(q instanceof CA0) || !(this.payload.q(str).i().N instanceof String)) {
                throw new JwtInvalidException(AbstractC1815Rl1.g("invalid JWT payload: claim ", str, " is not a string."));
            }
        }
    }

    private void validateTimestampClaim(String str) {
        if (this.payload.N.containsKey(str)) {
            AbstractC8504xA0 q = this.payload.q(str);
            q.getClass();
            if (!(q instanceof CA0) || !(this.payload.q(str).i().N instanceof Number)) {
                throw new JwtInvalidException(AbstractC1815Rl1.g("invalid JWT payload: claim ", str, " is not a number."));
            }
            double f = this.payload.q(str).i().f();
            if (f > 2.53402300799E11d || f < 0.0d) {
                throw new JwtInvalidException(AbstractC1815Rl1.g("invalid JWT payload: claim ", str, " has an invalid timestamp"));
            }
        }
    }

    public Set<String> customClaimNames() {
        HashSet hashSet = new HashSet();
        Iterator it = ((C3537dJ0) this.payload.N.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!JwtNames.isRegisteredName(str)) {
                hashSet.add(str);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public List<String> getAudiences() {
        if (!hasAudiences()) {
            throw new JwtInvalidException("claim aud does not exist");
        }
        AbstractC8504xA0 q = this.payload.q("aud");
        q.getClass();
        if (q instanceof CA0) {
            if (q.i().N instanceof String) {
                return Collections.unmodifiableList(Arrays.asList(q.l()));
            }
            throw new JwtInvalidException(String.format("invalid audience: got %s; want a string", q));
        }
        if (!(q instanceof C7254sA0)) {
            throw new JwtInvalidException("claim aud is not a string or a JSON array");
        }
        C7254sA0 g = q.g();
        ArrayList arrayList = g.N;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            AbstractC8504xA0 o = g.o(i);
            o.getClass();
            if (!(o instanceof CA0) || !(g.o(i).i().N instanceof String)) {
                throw new JwtInvalidException(String.format("invalid audience: got %s; want a string", g.o(i)));
            }
            arrayList2.add(g.o(i).l());
        }
        return Collections.unmodifiableList(arrayList2);
    }

    public Boolean getBooleanClaim(String str) {
        JwtNames.validate(str);
        if (!this.payload.N.containsKey(str)) {
            throw new JwtInvalidException(AbstractC1815Rl1.g("claim ", str, " does not exist"));
        }
        AbstractC8504xA0 q = this.payload.q(str);
        q.getClass();
        if ((q instanceof CA0) && (this.payload.q(str).i().N instanceof Boolean)) {
            return Boolean.valueOf(this.payload.q(str).e());
        }
        throw new JwtInvalidException(AbstractC1815Rl1.g("claim ", str, " is not a boolean"));
    }

    public Instant getExpiration() {
        return getInstant("exp");
    }

    public Instant getIssuedAt() {
        return getInstant("iat");
    }

    public String getIssuer() {
        return getStringClaimInternal("iss");
    }

    public String getJsonArrayClaim(String str) {
        JwtNames.validate(str);
        if (!this.payload.N.containsKey(str)) {
            throw new JwtInvalidException(AbstractC1815Rl1.g("claim ", str, " does not exist"));
        }
        AbstractC8504xA0 q = this.payload.q(str);
        q.getClass();
        if (q instanceof C7254sA0) {
            return this.payload.q(str).g().toString();
        }
        throw new JwtInvalidException(AbstractC1815Rl1.g("claim ", str, " is not a JSON array"));
    }

    public String getJsonObjectClaim(String str) {
        JwtNames.validate(str);
        if (!this.payload.N.containsKey(str)) {
            throw new JwtInvalidException(AbstractC1815Rl1.g("claim ", str, " does not exist"));
        }
        AbstractC8504xA0 q = this.payload.q(str);
        q.getClass();
        if (q instanceof AA0) {
            return this.payload.q(str).h().toString();
        }
        throw new JwtInvalidException(AbstractC1815Rl1.g("claim ", str, " is not a JSON object"));
    }

    public String getJsonPayload() {
        return this.payload.toString();
    }

    public String getJwtId() {
        return getStringClaimInternal("jti");
    }

    public Instant getNotBefore() {
        return getInstant("nbf");
    }

    public Double getNumberClaim(String str) {
        JwtNames.validate(str);
        if (!this.payload.N.containsKey(str)) {
            throw new JwtInvalidException(AbstractC1815Rl1.g("claim ", str, " does not exist"));
        }
        AbstractC8504xA0 q = this.payload.q(str);
        q.getClass();
        if ((q instanceof CA0) && (this.payload.q(str).i().N instanceof Number)) {
            return Double.valueOf(this.payload.q(str).f());
        }
        throw new JwtInvalidException(AbstractC1815Rl1.g("claim ", str, " is not a number"));
    }

    public String getStringClaim(String str) {
        JwtNames.validate(str);
        return getStringClaimInternal(str);
    }

    public String getSubject() {
        return getStringClaimInternal("sub");
    }

    public String getTypeHeader() {
        if (this.typeHeader.isPresent()) {
            return this.typeHeader.get();
        }
        throw new JwtInvalidException("type header is not set");
    }

    public boolean hasAudiences() {
        return this.payload.N.containsKey("aud");
    }

    public boolean hasBooleanClaim(String str) {
        JwtNames.validate(str);
        if (this.payload.N.containsKey(str)) {
            AbstractC8504xA0 q = this.payload.q(str);
            q.getClass();
            if ((q instanceof CA0) && (this.payload.q(str).i().N instanceof Boolean)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasExpiration() {
        return this.payload.N.containsKey("exp");
    }

    public boolean hasIssuedAt() {
        return this.payload.N.containsKey("iat");
    }

    public boolean hasIssuer() {
        return this.payload.N.containsKey("iss");
    }

    public boolean hasJsonArrayClaim(String str) {
        JwtNames.validate(str);
        if (this.payload.N.containsKey(str)) {
            AbstractC8504xA0 q = this.payload.q(str);
            q.getClass();
            if (q instanceof C7254sA0) {
                return true;
            }
        }
        return false;
    }

    public boolean hasJsonObjectClaim(String str) {
        JwtNames.validate(str);
        if (this.payload.N.containsKey(str)) {
            AbstractC8504xA0 q = this.payload.q(str);
            q.getClass();
            if (q instanceof AA0) {
                return true;
            }
        }
        return false;
    }

    public boolean hasJwtId() {
        return this.payload.N.containsKey("jti");
    }

    public boolean hasNotBefore() {
        return this.payload.N.containsKey("nbf");
    }

    public boolean hasNumberClaim(String str) {
        JwtNames.validate(str);
        if (this.payload.N.containsKey(str)) {
            AbstractC8504xA0 q = this.payload.q(str);
            q.getClass();
            if ((q instanceof CA0) && (this.payload.q(str).i().N instanceof Number)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasStringClaim(String str) {
        JwtNames.validate(str);
        if (this.payload.N.containsKey(str)) {
            AbstractC8504xA0 q = this.payload.q(str);
            q.getClass();
            if ((q instanceof CA0) && (this.payload.q(str).i().N instanceof String)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasSubject() {
        return this.payload.N.containsKey("sub");
    }

    public boolean hasTypeHeader() {
        return this.typeHeader.isPresent();
    }

    public boolean isNullClaim(String str) {
        JwtNames.validate(str);
        try {
            return C9004zA0.N.equals(this.payload.q(str));
        } catch (BA0 unused) {
            return false;
        }
    }

    public String toString() {
        AA0 aa0 = new AA0();
        if (this.typeHeader.isPresent()) {
            aa0.m("typ", new CA0(this.typeHeader.get()));
        }
        return aa0 + "." + this.payload;
    }

    private RawJwt(Builder builder) {
        if (!builder.payload.N.containsKey("exp") && !builder.withoutExpiration) {
            throw new IllegalArgumentException("neither setExpiration() nor withoutExpiration() was called");
        }
        if (builder.payload.N.containsKey("exp") && builder.withoutExpiration) {
            throw new IllegalArgumentException("setExpiration() and withoutExpiration() must not be called together");
        }
        this.typeHeader = builder.typeHeader;
        this.payload = builder.payload.d();
    }

    private RawJwt(Optional<String> optional, String str) {
        this.typeHeader = optional;
        this.payload = JsonUtil.parseJson(str);
        validateStringClaim("iss");
        validateStringClaim("sub");
        validateStringClaim("jti");
        validateTimestampClaim("exp");
        validateTimestampClaim("nbf");
        validateTimestampClaim("iat");
        validateAudienceClaim();
    }
}
