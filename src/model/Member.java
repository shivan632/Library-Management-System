package model;

/**
 * Represents a registered library member eligible to borrow books.
 */
public class Member {

    private String memberId;
    private String name;
    private String contactDetails;

    /**
     * Constructs a member with default contact details ("N/A").
     *
     * @param memberId unique member identifier
     * @param name     full name of the member
     */
    public Member(String memberId, String name) {
        this(memberId, name, "N/A");
    }

    /**
     * Constructs a member with full contact details.
     *
     * @param memberId       unique member identifier
     * @param name           full name of the member
     * @param contactDetails phone number or email address
     */
    public Member(String memberId, String name, String contactDetails) {
        setMemberId(memberId);
        setName(name);
        setContactDetails(contactDetails);
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be empty.");
        }
        this.memberId = memberId.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Member name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getContactDetails() {
        return contactDetails;
    }

    public void setContactDetails(String contactDetails) {
        if (contactDetails == null || contactDetails.trim().isEmpty()) {
            throw new IllegalArgumentException("Contact details cannot be empty.");
        }
        this.contactDetails = contactDetails.trim();
    }

    /**
     * Returns a formatted row representation of the member.
     *
     * @return formatted member row
     */
    public String displayDetails() {
        return String.format("%-10s | %-25s | %-30s", memberId, name, contactDetails);
    }

    @Override
    public String toString() {
        return String.format(
                "Member [ID=%s, Name=%s, Contact=%s]",
                memberId, name, contactDetails
        );
    }
}
