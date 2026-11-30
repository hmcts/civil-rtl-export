package uk.gov.hmcts.reform.civil.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum RegistrationType {

    JUDGMENT_REGISTERED("R", "judgmentRegistered"),
    JUDGMENT_CANCELLED("C", "judgmentCancelled"),
    JUDGMENT_SATISFIED("S", "judgmentSatisfied"),
    JUDGMENT_MODIFIED("M", "judgmentModified"),
    ADMIN_ORDER_REGISTERED("A", "adminOrderRegistered"),
    ADMIN_ORDER_REVOKED("K", "adminOrderRevoked"),
    ADMIN_ORDER_VARIED("V", "adminOrderVaried");

    private final String regType;

    private final String civilName;

    RegistrationType(String regType, String civilName) {
        this.regType = regType;
        this.civilName = civilName;
    }

    @JsonCreator
    public static RegistrationType fromValue(String value) {
        for (RegistrationType type : values()) {
            if (type.regType.equals(value) || type.civilName.equals(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown registration type: " + value);
    }

    @JsonValue
    public String getRegType() {
        return regType;
    }
}
