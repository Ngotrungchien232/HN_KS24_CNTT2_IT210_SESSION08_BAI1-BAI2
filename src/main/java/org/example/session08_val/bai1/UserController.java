package org.example.session08_val.bai1;

import jakarta.validation.Valid;
import org.example.session08_val.bai1.AddressDto;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<?> updateAddress(
            @Valid @RequestBody AddressDto addressDto,
            BindingResult bindingResult) {

        // Nếu có lỗi validation → trả về 400 Bad Request thay vì 500
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error ->
                    errors.put(error.getField(), error.getDefaultMessage())
            );
            return ResponseEntity.badRequest().body(errors);
        }

        // Logic lưu database ở đây...
        return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
    }
}