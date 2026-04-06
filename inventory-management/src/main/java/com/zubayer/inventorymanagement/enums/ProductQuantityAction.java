package com.zubayer.inventorymanagement.enums;

import java.util.Set;
import java.util.Arrays;
import java.util.stream.Collectors;

public enum ProductQuantityAction {
    ADD, REMOVE;

    private static final Set<String> NAMES = Arrays.stream(ProductQuantityAction.values())
            .map(Enum::name)
            .collect(Collectors.toUnmodifiableSet());

    public static boolean isValidAction(String action) {
        return action != null && NAMES.contains(action.toUpperCase());
    }

}
