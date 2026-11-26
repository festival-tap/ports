/**
 * <h1>Hexagonal Boundary Contract ({@code festival-tap/ports})</h1>
 *
 * <p>This package and its subpackages define the sole external contract of the
 * Festival Tap domain core. Any driving adapter (e.g., REST API, CLI, event consumer)
 * or driven adapter (e.g., persistence, pricing, messaging) must be able to compile
 * and operate knowing <strong>only</strong> this module, with zero compile-time
 * visibility into {@code festival-tap/core} domain internals.</p>
 *
 * <h2>1. Package Structure &amp; File Placement Rules</h2>
 * <ul>
 *   <li>{@code com.festival.tap.core.ports.in} — Inbound use-case interfaces defining
 *       operations offered by the core.</li>
 *   <li>{@code com.festival.tap.core.ports.in.command} — Passive boundary command records.
 *       Enforce structural presence and wire normalization only; domain invariants
 *       belong in {@code festival-tap/core}.</li>
 *   <li>{@code com.festival.tap.core.ports.out} — Outbound SPI interfaces required by
 *       the core from external infrastructure.</li>
 *   <li>{@code com.festival.tap.core.ports.dto} — Immutable boundary data transfer records
 *       returned across ports. Use-case methods must return these DTOs rather than
 *       internal domain entities or aggregates.</li>
 *   <li>{@code com.festival.tap.core.ports.exception} — Transport-neutral boundary
 *       exceptions and {@link com.festival.tap.core.ports.exception.PortErrorCategory}
 *       classifications exposed to adapters.</li>
 * </ul>
 *
 * <h2>2. JPMS &amp; Multi-Module Isolation Rules (Avoiding Split Packages)</h2>
 * <p>Because {@code festival-tap/ports} and {@code festival-tap/core} are compiled as
 * separate modules/artifacts, packages must never overlap across modules:</p>
 * <ul>
 *   <li><strong>Never share package names with {@code core}:</strong> Java Platform Module
 *       System (JPMS) forbids split packages across modules. Keep all {@code core} domain
 *       models, value objects, use-case implementations, and domain-specific exceptions
 *       under distinct packages (e.g., {@code com.festival.tap.core.domain.model},
 *       {@code com.festival.tap.core.domain.exception},
 *       {@code com.festival.tap.core.application}).</li>
 *   <li><strong>No upward or framework dependencies:</strong> This module must depend only
 *       on the Java standard library. Never introduce Spring, Jackson, HTTP/REST types,
 *       persistence annotations, or references to {@code festival-tap/core} here.</li>
 *   <li><strong>Consistent plural naming:</strong> All boundary types live under
 *       {@code com.festival.tap.core.ports.*} (plural). Do not recreate legacy
 *       {@code com.festival.tap.core.port.*} (singular) packages.</li>
 * </ul>
 *
 * <h2>3. Exception Contract &amp; Adapter Translation</h2>
 * <p>Adapters must never import or downcast to internal {@code core} domain exceptions
 * (such as {@code TapAlreadyOpenException} or {@code SequenceConflictException}).
 * Instead, error translation relies strictly on the types in
 * {@code com.festival.tap.core.ports.exception}:</p>
 * <ul>
 *   <li>{@link com.festival.tap.core.ports.exception.InvalidTapCommandException}
 *       ({@code INVALID_INPUT}) — Structural command validation failure (e.g., HTTP 400).</li>
 *   <li>{@link com.festival.tap.core.ports.exception.TapNotFoundException}
 *       ({@code NOT_FOUND}) — Target tap resource does not exist (e.g., HTTP 404).</li>
 *   <li>{@link com.festival.tap.core.ports.exception.TapConflictException}
 *       ({@code CONFLICT}) — State-transition or sequence conflict; carries specific
 *       domain {@code errorCode} values (e.g., {@code TAP_ALREADY_OPEN},
 *       {@code SEQUENCE_CONFLICT}) for HTTP 409 mapping without exposing {@code core} classes.</li>
 *   <li>{@link com.festival.tap.core.ports.exception.FestivalException}
 *       ({@code INTERNAL_ERROR} / fallback) — Base contract exception; inspects
 *       {@code category()} and {@code errorCode()} for transport mapping (e.g., HTTP 500).</li>
 * </ul>
 *
 * <h2>4. Checklist for Adding New Files</h2>
 * <ul>
 *   <li><strong>Is it a domain entity, value object, or business invariant?</strong>
 *       Place it in {@code festival-tap/core} ({@code domain.model} / {@code domain.exception}).</li>
 *   <li><strong>Is it an external contract input, output DTO, port interface, or boundary error?</strong>
 *       Place it in the matching {@code com.festival.tap.core.ports.*} subpackage and ensure
 *       it is exported in {@code module-info.java}.</li>
 *   <li><strong>Is it HTTP, JSON, authentication, or database-specific?</strong>
 *       Place it in the corresponding adapter module (e.g., {@code adapter.web} or
 *       {@code adapter.persistence}).</li>
 * </ul>
 */
package com.festival.tap.core.ports;