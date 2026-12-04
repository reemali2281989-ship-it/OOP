import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Library {

    private Map<String, LibraryItem> catalog;
    private Map<String, Member> members;
    private Set<String> borrowedIds;

    public Library() {

        catalog = new HashMap<>();
        members = new HashMap<>();
        borrowedIds = new HashSet<>();
    }

    public void addItem(LibraryItem item) {
        catalog.put(item.getId(), item);
    }

    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
    }

    public void borrowItem(String memberId, String itemId)
            throws LibraryException {

        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException("Member not found");
        }

        if (item == null) {
            throw new LibraryException("Item not found");
        }

        if (item.isBorrowed()) {
            throw new LibraryException("Item already borrowed");
        }

        if (!member.canBorrowMore()) {
            throw new LibraryException("Borrow limit reached");
        }

        item.borrowItem();

        member.addBorrowedItem(item);

        borrowedIds.add(itemId);
    }

    public void returnItem(String memberId, String itemId)
            throws LibraryException {

        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException("Member not found");
        }

        if (item == null) {
            throw new LibraryException("Item not found");
        }

        if (!member.hasItem(item)) {
            throw new LibraryException(
                    "Member does not have this item"
            );
        }

        item.returnItem();

        member.removeBorrowedItem(item);

        borrowedIds.remove(itemId);
    }

    public void listCatalog() {

        for (LibraryItem item : catalog.values()) {

            System.out.println(
                    item.getDetails()
            );
        }
    }

    public void printReport() {

        System.out.println("\n===== REPORT =====");

        System.out.println(
                "Total Items: " +
                        catalog.size()
        );

        System.out.println(
                "Total Members: " +
                        members.size()
        );

        System.out.println(
                "Borrowed Items: " +
                        borrowedIds.size()
        );

        System.out.println(
                "Total Created Items: " +
                        LibraryItem.getTotalItemsCreated()
        );
    }
}