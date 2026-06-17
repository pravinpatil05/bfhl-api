package com.pravin.api.service;

import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;
import java.util.Map;
import java.util.HashMap;
import java.util.Comparator;

import com.pravin.api.dto.ResponseDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public ResponseDto process(
        List<String> data,
        String requestId) {

    long startTime = System.currentTimeMillis();

    ResponseDto response = new ResponseDto();

    response.setSuccess(true);
    response.setRequest_id(requestId);

    List<String> oddNumbers = new ArrayList<>();
    List<String> evenNumbers = new ArrayList<>();
    List<String> alphabets = new ArrayList<>();
    List<String> specialCharacters = new ArrayList<>();

    long sum = 0;

    String largestNumber = null;
    String smallestNumber = null;

    List<String> allNumbers = new ArrayList<>();

    String longestAlphabeticValue = null;
    String shortestAlphabeticValue = null;

    Set<String> uniqueElements = new HashSet<>();
    boolean containsDuplicates = false;

    Map<String, Integer> alphabetFrequency = new HashMap<>();
    int vowelCount = 0;

    for (String item : data) {
        if (!uniqueElements.add(item)) {
        containsDuplicates = true;
        }

        if (item.matches("\\d+")) {

            long number = Long.parseLong(item);
            allNumbers.add(item);

            sum += number;

            if (number % 2 == 0) {
                evenNumbers.add(item);
            } else {
                oddNumbers.add(item);
            }

            if (largestNumber == null ||
                    number > Long.parseLong(largestNumber)) {
                largestNumber = item;
            }

            if (smallestNumber == null ||
                    number < Long.parseLong(smallestNumber)) {
                smallestNumber = item;
            }

        } else if (item.matches("[a-zA-Z]+")) {

            alphabets.add(item);
            if (longestAlphabeticValue == null || item.length() > longestAlphabeticValue.length()) {
                longestAlphabeticValue = item;
            }

        if (shortestAlphabeticValue == null ||
                item.length() < shortestAlphabeticValue.length()) {
            shortestAlphabeticValue = item;
        }

            for (char c : item.toLowerCase().toCharArray()) {

                String letter = String.valueOf(c);

                alphabetFrequency.put(
                        letter,
                        alphabetFrequency.getOrDefault(letter, 0) + 1
                );

                if ("aeiou".indexOf(c) >= 0) {
                    vowelCount++;
                }
            }
        } else {

            specialCharacters.add(item);
        }
    }
    allNumbers.sort(
        Comparator.comparingLong(Long::parseLong)
    );
        response.setOdd_numbers(oddNumbers);
        response.setEven_numbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(specialCharacters);
        response.setSum(String.valueOf(sum));
        response.setLargest_number(largestNumber);
        response.setSmallest_number(smallestNumber);
        response.setNumber_count(oddNumbers.size() + evenNumbers.size());
        response.setAlphabet_count(alphabets.size());
        response.setSpecial_character_count(specialCharacters.size());
        response.setProcessing_time_ms(System.currentTimeMillis() - startTime);
        response.setContains_duplicates(containsDuplicates);
        response.setUnique_element_count(uniqueElements.size());
        response.setAlphabet_frequency(alphabetFrequency);
        response.setVowel_count(vowelCount);
        response.setSorted_numbers(allNumbers);
        response.setLongest_alphabetic_value(longestAlphabeticValue);
        response.setShortest_alphabetic_value(shortestAlphabeticValue);

        return response;
    }
}