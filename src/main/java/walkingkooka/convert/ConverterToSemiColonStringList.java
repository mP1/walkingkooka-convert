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

import walkingkooka.Either;
import walkingkooka.collect.list.HasSemiColonStringList;
import walkingkooka.collect.list.SemiColonStringList;

/**
 * A {@link Converter} that supports converting {@link HasSemiColonStringList} to {@link SemiColonStringList}.
 */
final class ConverterToSemiColonStringList<C extends ConverterContext> implements ShortCircuitingConverter<C> {

    /**
     * Type safe getter
     */
    static <C extends ConverterContext> ConverterToSemiColonStringList<C> instance() {
        return INSTANCE;
    }

    /**
     * Singleton
     */
    final static ConverterToSemiColonStringList INSTANCE = new ConverterToSemiColonStringList<>();

    private ConverterToSemiColonStringList() {
        super();
    }

    @Override
    public boolean canConvert(final Object value,
                              final Class<?> type,
                              final C context) {
        return value instanceof HasSemiColonStringList &&
            SemiColonStringList.class == type;
    }

    @Override
    public <T> Either<T, String> doConvert(final Object value,
                                           final Class<T> type,
                                           final C context) {
        return this.successfulConversion(
            ((HasSemiColonStringList) value).semiColonStringList(),
            type
        );
    }

    // Object...........................................................................................................

    @Override
    public String toString() {
        return "to " + SemiColonStringList.class.getSimpleName();
    }
}
