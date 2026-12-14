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

import walkingkooka.datetime.DateTimeContext;
import walkingkooka.math.DecimalNumberContext;
import walkingkooka.reflect.PublicStaticHelper;
import walkingkooka.text.cursor.parser.Parser;
import walkingkooka.text.cursor.parser.ParserContext;
import walkingkooka.text.cursor.parser.ParserToken;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Factory methods for numerous {@link Converter converters}.
 */
public final class Converters implements PublicStaticHelper {

    /**
     * Parameter to use as the offset for java date/datetimes
     */
    public final static long JAVA_EPOCH_OFFSET = 0;

    /**
     * Constant to use to convert date/datetimes to an excel/spreadsheet number.
     * A numeric value of 0 when formatted as a date/datetime shows a date component of 1899/12/30.
     * <a href="https://support.microsoft.com/en-us/office/date-systems-in-excel-e7fe7167-48a9-4b96-bb53-5612a800b487">Date systems in Excel</a>
     */
    public final static long EXCEL_1900_DATE_SYSTEM_OFFSET = LocalDate.of(1899, 12, 30).toEpochDay();

    /**
     * Constant to use to convert date/datetimes to an excel/spreadsheet number.
     * A numeric value of 0 when formatted as a date/datetime shows a date component of 1904/1/1.
     * <a href="https://support.microsoft.com/en-us/office/date-systems-in-excel-e7fe7167-48a9-4b96-bb53-5612a800b487">Date systems in Excel</a>
     */
    public final static long EXCEL_1904_DATE_SYSTEM_OFFSET = LocalDate.of(1904, 1, 1).toEpochDay();

    /**
     * Hours per day.
     */
    private static final long HOURS_PER_DAY = 24;

    /**
     * Mins per day.
     */
    private static final long MINUTES_PER_HOUR = 60;

    /**
     * Seconds per day.
     */
    private static final long SECONDS_PER_MINUTE = 60;

    /**
     * Nanos per second.
     */
    static final long NANOS_PER_SECOND = 1000_000_000L;

    /**
     * Nanos per minute.
     */
    private static final long NANOS_PER_MINUTE = NANOS_PER_SECOND * SECONDS_PER_MINUTE;

    /**
     * Nanos per hour.
     */
    private static final long NANOS_PER_HOUR = NANOS_PER_MINUTE * MINUTES_PER_HOUR;

    /**
     * Nanos per day.
     */
    static final long NANOS_PER_DAY = NANOS_PER_HOUR * HOURS_PER_DAY;

    /**
     * {@see ConverterBinaryToString}
     */
    public static <C extends ConverterContext> Converter<C> binaryToString() {
        return ConverterBinaryToString.instance();
    }

    /**
     * {@see ConverterBooleanToNumber}
     */
    public static <C extends ConverterContext> Converter<C> booleanToNumber() {
        return ConverterBooleanToNumber.instance();
    }

    /**
     * {@see ConverterChain}
     */
    public static <C extends ConverterContext> Converter<C> chain(final Converter<C> first,
                                                                  final Class<?> intermediateType,
                                                                  final Converter<C> second) {
        return ConverterChain.with(
            first,
            intermediateType,
            second
        );
    }

    /**
     * {@see ConverterCharacterOrStringToString}
     */
    public static <C extends ConverterContext> Converter<C> characterOrStringToString() {
        return ConverterCharacterOrStringToString.instance();
    }

    /**
     * {@see ConverterCharacterOrCharSequenceOrHasTextOrStringToCharacterOrCharSequenceOrString}
     */
    public static <C extends ConverterContext> Converter<C> characterOrCharSequenceOrHasTextOrStringToCharacterOrCharSequenceOrString() {
        return ConverterCharacterOrCharSequenceOrHasTextOrStringToCharacterOrCharSequenceOrString.instance();
    }

    /**
     * {@see ConverterCollection}
     */
    public static <C extends ConverterContext> Converter<C> collection(final List<Converter<C>> converters) {
        return ConverterCollection.with(converters);
    }

    /**
     * {@see ConverterCollectionToList}
     */
    public static <C extends ConverterContext> Converter<C> collectionToList() {
        return ConverterCollectionToList.instance();
    }

    /**
     * {@see ConverterCollectionTo}
     */
    public static <C extends ConverterContext> Converter<C> collectionTo() {
        return ConverterCollectionTo.instance();
    }

    /**
     * {@see ConverterCurrencyCodeToCurrency}
     */
    public static <C extends ConverterContext> Converter<C> currencyCodeToCurrency() {
        return ConverterCurrencyCodeToCurrency.instance();
    }

    /**
     * {@see ConverterCurrencyValueTo}
     */
    public static <C extends ConverterContext> Converter<C> currencyValueTo() {
        return ConverterCurrencyValueTo.instance();
    }

    /**
     * {@see ConverterCurrencyValueToNumber}
     */
    public static <C extends ConverterContext> Converter<C> currencyValueToNumber() {
        return ConverterCurrencyValueToNumber.instance();
    }

    /**
     * {@see ConverterCustomToString}
     */
    public static <C extends ConverterContext> Converter<C> customToString(final Converter<C> converter,
                                                                           final String toString) {
        return ConverterCustomToString.wrap(converter, toString);
    }

    /**
     * {@see FakeConverter}
     */
    public static <C extends ConverterContext> Converter<C> fake() {
        return new FakeConverter<>();
    }

    /**
     * {@see ConverterTemporalLocalDateToLocalDateTime}
     */
    public static <C extends ConverterContext> Converter<C> localDateToLocalDateTime() {
        return ConverterTemporalLocalDateToLocalDateTime.instance();
    }

    /**
     * {@see ConverterTemporalLocalDateToNumber}
     */
    public static <C extends ConverterContext> Converter<C> localDateToNumber() {
        return ConverterTemporalLocalDateToNumber.instance();
    }

    /**
     * {@see ConverterDateTimeFormatterLocalDateToStringDateTimeFormatter}
     */
    public static <C extends ConverterContext> Converter<C> localDateToString(final Function<DateTimeContext, DateTimeFormatter> formatter) {
        return ConverterDateTimeFormatterLocalDateToStringDateTimeFormatter.with(formatter);
    }

    /**
     * {@see ConverterTemporalLocalDateTimeToLocalDate}
     */
    public static <C extends ConverterContext> Converter<C> localDateTimeToLocalDate() {
        return ConverterTemporalLocalDateTimeToLocalDate.instance();
    }

    /**
     * {@see ConverterTemporalLocalDateTimeToLocalTime}
     */
    public static <C extends ConverterContext> Converter<C> localDateTimeToLocalTime() {
        return ConverterTemporalLocalDateTimeToLocalTime.instance();
    }

    /**
     * {@see ConverterTemporalLocalDateTimeToNumber}
     */
    public static <C extends ConverterContext> Converter<C> localDateTimeToNumber() {
        return ConverterTemporalLocalDateTimeToNumber.instance();
    }

    /**
     * {@see ConverterDateTimeFormatterLocalDateTimeToStringDateTimeFormatter}
     */
    public static <C extends ConverterContext> Converter<C> localDateTimeToString(final Function<DateTimeContext, DateTimeFormatter> formatter) {
        return ConverterDateTimeFormatterLocalDateTimeToStringDateTimeFormatter.with(formatter);
    }
    
    /**
     * {@see ConverterLocaleToString}
     */
    public static <C extends ConverterContext> Converter<C> localeToString() {
        return ConverterLocaleToString.instance();
    }

    /**
     * {@see ConverterLocalTimeToLocalDateTime}
     */
    public static <C extends ConverterContext> Converter<C> localTimeToLocalDateTime() {
        return ConverterLocalTimeToLocalDateTime.instance();
    }

    /**
     * {@see ConverterLocalTimeToNumber}
     */
    public static <C extends ConverterContext> Converter<C> localTimeToNumber() {
        return ConverterLocalTimeToNumber.instance();
    }

    /**
     * {@see ConverterDateTimeFormatterLocalTimeToStringDateTimeFormatter}
     */
    public static <C extends ConverterContext> Converter<C> localTimeToString(final Function<DateTimeContext, DateTimeFormatter> formatter) {
        return ConverterDateTimeFormatterLocalTimeToStringDateTimeFormatter.with(formatter);
    }

    /**
     * {@see ConverterLocaleToDateTimeSymbols}
     */
    public static <C extends ConverterContext> Converter<C> localeToDateTimeSymbols() {
        return ConverterLocaleToDateTimeSymbols.instance();
    }

    /**
     * {@see ConverterLocaleToDecimalNumberSymbols}
     */
    public static <C extends ConverterContext> Converter<C> localeToDecimalNumberSymbols() {
        return ConverterLocaleToDecimalNumberSymbols.instance();
    }

    /**
     * {@see ConverterPredicatedMapper}
     */
    public static <S, D, C extends ConverterContext> Converter<C> mapper(final Predicate<Object> source,
                                                                         final Predicate<Class<?>> target,
                                                                         final Function<S, D> converter) {
        return ConverterPredicatedMapper.with(source, target, converter);
    }

    /**
     * {@see ConverterNever}
     */
    public static <C extends ConverterContext> Converter<C> never() {
        return ConverterNever.instance();
    }

    /**
     * {@see ConverterNumberToBoolean}
     */
    public static <C extends ConverterContext> Converter<C> numberToBoolean() {
        return ConverterNumberToBoolean.instance();
    }

    /**
     * {@see ConverterNumberToCurrencyValue}
     */
    public static <C extends ConverterContext> Converter<C> numberToCurrencyValue() {
        return ConverterNumberToCurrencyValue.instance();
    }

    /**
     * {@see ConverterNumberToLocalDate}
     */
    public static <C extends ConverterContext> Converter<C> numberToLocalDate() {
        return ConverterNumberToLocalDate.instance();
    }

    /**
     * {@see ConverterNumberToLocalDateTime}
     */
    public static <C extends ConverterContext> Converter<C> numberToLocalDateTime() {
        return ConverterNumberToLocalDateTime.instance();
    }

    /**
     * {@see ConverterNumberToLocalTime}
     */
    public static <C extends ConverterContext> Converter<C> numberToLocalTime() {
        return ConverterNumberToLocalTime.instance();
    }

    /**
     * {@see ConverterNumberToNumber}
     */
    public static <C extends ConverterContext> Converter<C> numberToNumber() {
        return ConverterNumberToNumber.instance();
    }

    /**
     * {@see ConverterDecimalFormatNumberToString}
     */
    public static <C extends ConverterContext> Converter<C> numberToString(final Function<DecimalNumberContext, DecimalFormat> decimalFormat) {
        return ConverterDecimalFormatNumberToString.with(decimalFormat);
    }

    /**
     * {@see ConverterToObject}
     */
    public static <C extends ConverterContext> Converter<C> object() {
        return ConverterToObject.instance();
    }

    /**
     * {@see ConverterObjectToString}
     */
    public static <C extends ConverterContext> Converter<C> objectToString() {
        return ConverterObjectToString.instance();
    }

    /**
     * {@see ConverterOptionalTo}
     */
    public static <C extends ConverterContext> Converter<C> optionalTo() {
        return ConverterOptionalTo.instance();
    }

    /**
     * {@see ConverterParser}
     */
    public static <V,
        P extends ParserContext,
        C extends ConverterContext> Converter<C> parser(final Class<V> parserValueType,
                                                        final Parser<P> parser,
                                                        final Function<C, P> converterContextToParserContext,
                                                        final BiFunction<ParserToken, C, V> parserTokenToValue) {
        return ConverterParser.with(
            parserValueType,
            parser,
            converterContextToParserContext,
            parserTokenToValue
        );
    }

    /**
     * {@see ConverterPropertiesToDateTimeSymbols}
     */
    public static <C extends ConverterContext> Converter<C> propertiesToDateTimeSymbols() {
        return ConverterPropertiesToDateTimeSymbols.instance();
    }

    /**
     * {@see ConverterPropertiesToDecimalNumberSymbols}
     */
    public static <C extends ConverterContext> Converter<C> propertiesToDecimalNumberSymbols() {
        return ConverterPropertiesToDecimalNumberSymbols.instance();
    }

    /**
     * {@see ConverterSimple}
     */
    public static <C extends ConverterContext> Converter<C> simple() {
        return ConverterSimple.instance();
    }

    /**
     * {@see ConverterStringToCharacterOrString}
     */
    public static <C extends ConverterContext> Converter<C> stringToCharacterOrString() {
        return ConverterStringToCharacterOrString.instance();
    }

    /**
     * {@see ConverterTextToBinary}
     */
    public static <C extends ConverterContext> Converter<C> textToBinary() {
        return ConverterTextToBinary.instance();
    }

    /**
     * {@see ConverterTextToCollectionListBooleanList}
     */
    public static <C extends ConverterContext> Converter<C> textToBooleanList() {
        return ConverterTextToCollectionListBooleanList.instance();
    }

    /**
     * {@see ConverterTextToCharset}
     */
    public static <C extends ConverterContext> Converter<C> textToCharset() {
        return ConverterTextToCharset.instance();
    }

    /**
     * {@see ConverterTextToCollectionListCsvStringList}
     */
    public static <C extends ConverterContext> Converter<C> textToCsvStringList() {
        return ConverterTextToCollectionListCsvStringList.instance();
    }

    /**
     * {@see ConverterTextToCurrency}
     */
    public static <C extends ConverterContext> Converter<C> textToCurrency() {
        return ConverterTextToCurrency.instance();
    }
    
    /**
     * {@see ConverterTextToCurrencyCode}
     */
    public static <C extends ConverterContext> Converter<C> textToCurrencyCode() {
        return ConverterTextToCurrencyCode.instance();
    }

    /**
     * {@see ConverterTextToCollectionSetCurrencyCodeSet}
     */
    public static <C extends ConverterContext> Converter<C> textToCurrencyCodeSet() {
        return ConverterTextToCollectionSetCurrencyCodeSet.instance();
    }

    /**
     * {@see ConverterTextToCurrencyValue}
     */
    public static <C extends ConverterContext> Converter<C> textToCurrencyValue() {
        return ConverterTextToCurrencyValue.instance();
    }

    /**
     * {@see ConverterTextToIndentation}
     */
    public static <C extends ConverterContext> Converter<C> textToIndentation() {
        return ConverterTextToIndentation.instance();
    }
    
    /**
     * {@see ConverterTextToLineEnding}
     */
    public static <C extends ConverterContext> Converter<C> textToLineEnding() {
        return ConverterTextToLineEnding.instance();
    }

    /**
     * {@see ConverterDateTimeFormatterStringToLocalDateDateTimeFormatter}
     */
    public static <C extends ConverterContext> Converter<C> textToLocalDate(final Function<DateTimeContext, DateTimeFormatter> formatter) {
        return ConverterDateTimeFormatterStringToLocalDateDateTimeFormatter.with(formatter);
    }

    /**
     * {@see ConverterTextToCollectionListLocalDateList}
     */
    public static <C extends ConverterContext> Converter<C> textToLocalDateList() {
        return ConverterTextToCollectionListLocalDateList.instance();
    }

    /**
     * {@see ConverterDateTimeFormatterStringToLocalDateTimeDateTimeFormatter}
     */
    public static <C extends ConverterContext> Converter<C> textToLocalDateTime(final Function<DateTimeContext, DateTimeFormatter> formatter) {
        return ConverterDateTimeFormatterStringToLocalDateTimeDateTimeFormatter.with(formatter);
    }

    /**
     * {@see ConverterTextToCollectionListLocalDateTimeList}
     */
    public static <C extends ConverterContext> Converter<C> textToLocalDateTimeList() {
        return ConverterTextToCollectionListLocalDateTimeList.instance();
    }

    /**
     * {@see ConverterDateTimeFormatterStringToLocalTimeDateTimeFormatter}
     */
    public static <C extends ConverterContext> Converter<C> textToLocalTime(final Function<DateTimeContext, DateTimeFormatter> formatter) {
        return ConverterDateTimeFormatterStringToLocalTimeDateTimeFormatter.with(formatter);
    }

    /**
     * {@see ConverterTextToCollectionListLocalTimeList}
     */
    public static <C extends ConverterContext> Converter<C> textToLocalTimeList() {
        return ConverterTextToCollectionListLocalTimeList.instance();
    }

    /**
     * {@see ConverterTextToLocale}
     */
    public static <C extends ConverterContext> Converter<C> textToLocale() {
        return ConverterTextToLocale.instance();
    }

    /**
     * {@see ConverterTextToLocaleLanguageTag}
     */
    public static <C extends ConverterContext> Converter<C> textToLocaleLanguageTag() {
        return ConverterTextToLocaleLanguageTag.instance();
    }

    /**
     * {@see ConverterTextToCollectionSetLocaleLanguageTagSet}
     */
    public static <C extends ConverterContext> Converter<C> textToLocaleLanguageTagSet() {
        return ConverterTextToCollectionSetLocaleLanguageTagSet.instance();
    }

    /**
     * {@see ConverterTextToLoggingLevel}
     */
    public static <C extends ConverterContext> Converter<C> textToLoggingLevel() {
        return ConverterTextToLoggingLevel.instance();
    }

    /**
     * {@see ConverterDecimalFormatStringToNumber}
     */
    public static <C extends ConverterContext> Converter<C> textToNumber(final Function<DecimalNumberContext, DecimalFormat> decimalFormat) {
        return ConverterDecimalFormatStringToNumber.with(decimalFormat);
    }

    /**
     * {@see ConverterTextToCollectionListNumberList}
     */
    public static <C extends ConverterContext> Converter<C> textToNumberList() {
        return ConverterTextToCollectionListNumberList.instance();
    }

    /**
     * {@see ConverterTextToPath}
     */
    public static <C extends ConverterContext> Converter<C> textToPath() {
        return ConverterTextToPath.instance();
    }
    
    /**
     * {@see ConverterTextToCollectionListPipeStringList}
     */
    public static <C extends ConverterContext> Converter<C> textToPipeStringList() {
        return ConverterTextToCollectionListPipeStringList.instance();
    }
    
    /**
     * {@see ConverterTextToProperties}
     */
    public static <C extends ConverterContext> Converter<C> textToProperties() {
        return ConverterTextToProperties.instance();
    }

    /**
     * {@see ConverterTextToCollectionListSemiColonStringList}
     */
    public static <C extends ConverterContext> Converter<C> textToSemiColonStringList() {
        return ConverterTextToCollectionListSemiColonStringList.instance();
    }
    
    /**
     * {@see ConverterTextToCollectionListStringList}
     */
    public static <C extends ConverterContext> Converter<C> textToStringList() {
        return ConverterTextToCollectionListStringList.instance();
    }

    /**
     * {@see ConverterTextToCollectionListTsvStringList}
     */
    public static <C extends ConverterContext> Converter<C> textToTsvStringList() {
        return ConverterTextToCollectionListTsvStringList.instance();
    }

    /**
     * {@see ConverterTextToZoneOffset}
     */
    public static <C extends ConverterContext> Converter<C> textToZoneOffset() {
        return ConverterTextToZoneOffset.instance();
    }

    /**
     * {@see ConverterToBinary}
     */
    public static <C extends ConverterContext> Converter<C> toBinary() {
        return ConverterToBinary.instance();
    }
    
    /**
     * {@see ConverterToBoolean}
     */
    public static <V, C extends ConverterContext> Converter<C> toBoolean(final Predicate<Object> source,
                                                                         final Predicate<Class<?>> target,
                                                                         final Predicate<Object> trueValue,
                                                                         final V trueAnswer,
                                                                         final V falseAnswer) {
        return ConverterToBoolean.with(
            source,
            target,
            trueValue,
            trueAnswer,
            falseAnswer
        );
    }

    /**
     * {@see ConverterToCsvStringList}
     */
    public static <C extends ConverterContext> Converter<C> toCsvStringList() {
        return ConverterToCsvStringList.instance();
    }

    /**
     * {@see ConverterToCurrency}
     */
    public static <C extends ConverterContext> Converter<C> toCurrency() {
        return ConverterToCurrency.instance();
    }

    /**
     * {@see ConverterToCurrencyCode}
     */
    public static <C extends ConverterContext> Converter<C> toCurrencyCode() {
        return ConverterToCurrencyCode.instance();
    }

    /**
     * {@see ConverterToCurrencyValue}
     */
    public static <C extends ConverterContext> Converter<C> toCurrencyValue() {
        return ConverterToCurrencyValue.instance();
    }

    /**
     * {@see ConverterToDateTimeSymbols}
     */
    public static <C extends ConverterContext> Converter<C> toDateTimeSymbols() {
        return ConverterToDateTimeSymbols.instance();
    }

    /**
     * {@see ConverterToDecimalNumberSymbols}
     */
    public static <C extends ConverterContext> Converter<C> toDecimalNumberSymbols() {
        return ConverterToDecimalNumberSymbols.instance();
    }

    /**
     * {@see ConverterLocaleToLocale}
     */
    public static <C extends ConverterContext> Converter<C> toLocale() {
        return ConverterLocaleToLocale.instance();
    }

    /**
     * {@see ConverterLocaleToLocaleLanguageTag}
     */
    public static <C extends ConverterContext> Converter<C> toLocaleLanguageTag() {
        return ConverterLocaleToLocaleLanguageTag.instance();
    }

    /**
     * {@see ConverterToMultiLineText}
     */
    public static <C extends ConverterContext> Converter<C> toMultiLineText() {
        return ConverterToMultiLineText.instance();
    }

    /**
     * {@see ConverterToPipeStringList}
     */
    public static <C extends ConverterContext> Converter<C> toPipeStringList() {
        return ConverterToPipeStringList.instance();
    }
    
    /**
     * {@see ConverterToProperties}
     */
    public static <C extends ConverterContext> Converter<C> toProperties() {
        return ConverterToProperties.instance();
    }

    /**
     * {@see ConverterToSemiColonStringList}
     */
    public static <C extends ConverterContext> Converter<C> toSemiColonStringList() {
        return ConverterToSemiColonStringList.instance();
    }
    
    /**
     * {@see ConverterToText}
     */
    public static <C extends ConverterContext> Converter<C> toText() {
        return ConverterToText.instance();
    }

    /**
     * {@see ConverterToTsvStringList}
     */
    public static <C extends ConverterContext> Converter<C> toTsvStringList() {
        return ConverterToTsvStringList.instance();
    }
    
    /**
     * {@see ConverterToValue}
     */
    public static <C extends ConverterContext> Converter<C> toValue() {
        return ConverterToValue.instance();
    }
    
    /**
     * Stop creation
     */
    private Converters() {
        throw new UnsupportedOperationException();
    }
}
