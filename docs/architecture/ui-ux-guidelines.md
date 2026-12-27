
# StreamPOS - UI/UX Design Guidelines

## 1. Design Objective

StreamPOS shall provide a modern, professional,
minimal and user-friendly web interface suitable
for real retail businesses.

The design shall prioritize fast cashier operations,
readability and consistent navigation.

## 2. Design Style

- Modern glassmorphism
- Subtle 3D depth
- Frosted-glass panels
- Soft shadows
- Rounded corners
- Minimal layouts
- Responsive web design
- Consistent typography and spacing
- Smooth, purposeful transitions

## 3. Primary Color Palette

| Color | Hex Code | Usage |
|---|---|---|
| Soft Ivory | #F9FBF5 | Main background |
| Soft Sage | #BFD6B6 | Cards, accents and secondary surfaces |
| Deep Forest | #2B3F2F | Sidebar, primary buttons and text |

These three colors shall form the primary brand theme.

Additional semantic colors may be used locally for:

- Success
- Warning
- Error
- Information
- Offline and synchronization statuses

They shall not replace the primary brand palette.

## 4. Global Design Tokens

```css
:root {
  --color-background: #F9FBF5;
  --color-accent: #BFD6B6;
  --color-primary: #2B3F2F;

  --radius-sm: 8px;
  --radius-md: 12px;
  --radius-lg: 16px;
  --radius-xl: 24px;
}
```

## 5. Glassmorphism Guidelines

- Use translucent ivory and sage surfaces.
- Apply subtle backdrop blur where supported.
- Use thin borders and soft forest-tinted shadows.
- Maintain readable text contrast.
- Provide solid-color fallbacks.
- Avoid excessive transparency and animation.
- Prioritize cashier screen performance.

## 6. Typography

Primary font: Inter or a suitable modern sans-serif fallback.

Typography shall remain:

- Clean
- Consistent
- Readable
- Professional

Use clear heading hierarchy and legible body text.

## 7. Shared UI Components

- Buttons
- Input fields
- Search bars
- Dropdown menus
- Data tables
- Dashboard statistic cards
- Navigation sidebar
- Header
- Modal dialogs
- Status badges
- Notifications
- Loading states
- Empty states
- Error messages
- Confirmation dialogs

## 8. Login Page

The login page shall contain:

- StreamPOS logo
- Username or email field
- Password field
- Show or hide password control
- Sign-in button
- Validation messages

There shall be no public registration page.

## 9. Owner Dashboard

The Owner dashboard shall display:

- Total sales
- Revenue
- Gross profit
- Daily and monthly trends
- Best-selling products
- Employee performance
- Manager account management
- Payroll approval
- Business reports and audit records

## 10. Manager Dashboard

The Manager dashboard shall provide:

- Product management
- Category management
- Supplier management
- Inventory management
- Low-stock alerts
- Cashier account management
- Employee management
- Attendance and shift management
- Leave and roster management
- Refund approvals
- Payroll preparation
- Synchronization conflict review

## 11. Cashier POS Interface

The Cashier interface shall prioritize speed
and operational simplicity.

### Header

- Cashier name
- Current shift information
- Online or offline status
- Pending synchronization count
- Profile and logout controls

### Product Area

- Product search
- Barcode input
- Camera scanner button
- Pair Phone button
- Product categories
- Product cards or list

### Cart Area

- Selected products
- Product quantities
- Unit prices
- Authorized discounts
- Remove-product controls
- Subtotal
- Total amount

### Payment Area

- Cash payment
- External card payment recording
- Amount received
- Change calculation
- Complete sale button
- Receipt printing

## 12. Smartphone Scanner Interface

The scanner shall operate through a web browser.

- Pair phone with an active desktop POS session
- Display camera preview
- Display barcode scanning area
- Request camera permission
- Show scan success or failure feedback
- Prevent repeated-frame duplicate scans
- Provide manual barcode entry fallback
- Support disconnecting the paired device

No native mobile application is required.

## 13. Offline UI Indicators

The application shall display clear statuses:

- Online
- Offline
- Synchronizing
- Pending transactions
- Synchronization failed
- Conflict requires review

Users shall be able to identify the connection status
without depending on color alone.

## 14. Responsive Design

The web interface shall support:

- Desktop computers
- Laptops
- Tablets
- Smartphone browsers

The main POS interface shall be desktop-first.
The phone scanner shall use a mobile-friendly layout.

## 15. Accessibility

- Readable text and sufficient color contrast
- Visible keyboard focus
- Accessible form labels
- Clear validation feedback
- Keyboard-friendly cashier operations
- Reduced-motion support
- Appropriately sized touch controls

## 16. Design Tools

- Figma for wireframes and prototypes
- Tailwind CSS for styling
- Lucide icons or equivalent consistent icon library
- Reusable React UI components

## Status

Initial UI/UX design guidelines.
Final screen designs will be reviewed before implementation.
