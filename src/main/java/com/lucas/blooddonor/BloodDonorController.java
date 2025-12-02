package com.lucas.blooddonor;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
public class BloodDonorController {

    @GetMapping
    public String showDonorForm(Model model) {
        model.addAttribute("donor", new Donor());
        return "donor_form";
    }

    @PostMapping("/submitDonorForm")
    public String processDonorForm(@Valid Donor donor, BindingResult bindingResult, Model model) {
        if (bindingResult.hasFieldErrors()) {
            List<FieldError> fieldErrors = bindingResult.getFieldErrors();
            Map<String, String> validationErrorMap = ErrorUtils.createErrorMap(fieldErrors);
            model.addAttribute("validationErrorMap", validationErrorMap);
            return "donor_form"; //outputs more user friendly error messages
        } else {
            String resultMessage;
            List<String> ineligibleReasons = new ArrayList<>();

            if (donor.getAge() < 16 ){
                ineligibleReasons.add("Age must be greater than 16");
            }

            if (donor.getWeight() < 110) {
                ineligibleReasons.add("Weight must be greater than 110");
            }

            //look at legnth of the list. if there are any reasons, then the user is inelligible.

            if (ineligibleReasons.isEmpty()) {
                resultMessage = "You may be eligible to donate blood";
            } else {
                resultMessage = "You are NOT eligible to donate blood.";
                //only add if donor is not eligible.
                model.addAttribute("ineligibleReasons", ineligibleReasons);

            }

            model.addAttribute("resultMessage", resultMessage);
            return "results";
        }
    }
}
