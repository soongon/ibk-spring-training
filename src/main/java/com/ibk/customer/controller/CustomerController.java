package com.ibk.customer.controller;

import com.ibk.customer.dto.CustomerDto;
import com.ibk.customer.dto.CustomerSearchDto;
import com.ibk.customer.svc.ICustomerSvc;
import com.ibk.customer.vo.CustomerVo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 고객 REST Controller
 * IBK POST 시스템의 Controller 역할:
 *   - 요청 수신 → DTO→VO 변환 → SVC 호출 → VO→DTO 변환 → 응답
 *   - 비즈니스 로직은 절대 Controller에 넣지 않음
 */
@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final ICustomerSvc customerSvc;  // 인터페이스 타입으로 주입

    @GetMapping
    public ResponseEntity<List<CustomerDto>> getAllCustomers() {
        List<CustomerVo> customers = customerSvc.getAllCustomers();
        List<CustomerDto> result = customers.stream()
                .map(this::toDto)
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/search")
    public ResponseEntity<List<CustomerDto>> searchCustomers(CustomerSearchDto searchDto) {
        List<CustomerVo> customers = customerSvc.searchCustomers(searchDto);
        List<CustomerDto> result = customers.stream()
                .map(this::toDto)
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerDto> getCustomer(@PathVariable Long id) {
        CustomerVo customer = customerSvc.getCustomerById(id);
        return ResponseEntity.ok(toDto(customer));
    }

    @PostMapping
    public ResponseEntity<CustomerDto> createCustomer(@RequestBody CustomerDto dto) {
        CustomerVo saved = customerSvc.registerCustomer(toVo(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerDto> updateCustomer(@PathVariable Long id,
                                                       @RequestBody CustomerDto dto) {
        CustomerVo updated = customerSvc.updateCustomer(id, toVo(dto));
        return ResponseEntity.ok(toDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        customerSvc.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * 공통 예외 처리 - 간단 버전
     * 실무에서는 @ControllerAdvice로 분리
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException e) {
        return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
    }

    // ── VO ↔ DTO 변환 ──

    private CustomerDto toDto(CustomerVo vo) {
        return CustomerDto.builder()
                .id(vo.getId())
                .name(vo.getName())
                .email(vo.getEmail())
                .phone(vo.getPhone())
                .status(vo.getStatus())
                .build();
    }

    private CustomerVo toVo(CustomerDto dto) {
        return CustomerVo.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .build();
    }
}
