export default function SupplementItem({ name, description, tip }) {
    return (
        <div className="supplements">
            <h4>🌿 {name}</h4>
            <p>{description}</p>
            <p><strong>Tip: </strong>{tip}</p>
        </div>
    );
}