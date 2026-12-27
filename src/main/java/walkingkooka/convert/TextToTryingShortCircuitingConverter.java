/*
 * Copyright 2019 Miroslav Pokorny (github.com/mP1)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package walkingkooka.convert;

/**
 * A {@link TryingShortCircuitingConverter} that automatically converts {@link Character}, {@link CharSequence}, {@link walkingkooka.text.HasText} or {@link String}
 * to an intermediate {@link String} and then invoking a {@link #parseText(String, Class, ConverterContext)} to complete
 * the process of converting a text like value into a target value.
 * A non-null value already of a supported target type is returned unchanged.
 */
public interface TextToTryingShortCircuitingConverter<C extends ConverterContext> extends TryingShortCircuitingConverter<C> {

    @Override
    default boolean canConvert(final Object value,
                               final Class<?> type,
                               final C context) {
        if (!this.isTargetType(
            value,
            type,
            context
        )) {
            return false;
        }
        return this.isAlreadyTargetType(value, type, context) ||
            context.canConvert(
                value,
                String.class
            );
    }

    boolean isTargetType(final Object value,
                         final Class<?> type,
                         final C context);

    @Override
    default Object tryConvertOrFail(final Object value,
                                    final Class<?> type,
                                    final C context) {
        if (this.isAlreadyTargetType(value, type, context)) {
            return value;
        }
        return this.parseText(
            context.convertOrFail(
                value,
                String.class
            ),
            type,
            context
        );
    }

    /**
     * Use the GWT-compatible class check, leaving null handling to the parser.
     * Converters targeting an interface can override this with an instanceof check.
     */
    default boolean isAlreadyTargetType(final Object value,
                                        final Class<?> type,
                                        final C context) {
        return null != value && Converters.simple().canConvert(value, type, context);
    }

    Object parseText(final String value,
                     final Class<?> type,
                     final C context);
}
